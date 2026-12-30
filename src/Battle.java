import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Battle {
	//Attributes
	private static final Random rng = new Random();
	private final Player PLAYER;
	private final Enemy ENEMY;
	private Scanner input;
	private int turn = 1;
	
	//Constructor
	public Battle(Player player, Enemy enemy, Scanner input) {
		PLAYER = player;
		ENEMY = enemy;
		this.input = input;
	}
	
	//Getter/Setter
	public Scanner getInput() {
		return input;
	}

	public void setInput(Scanner input) {
		this.input = input;
	}

	public int getTurn() {
		return turn;
	}

	public void setTurn(int turn) {
		this.turn = turn;
	}

	public Player getPlayer() {
		return PLAYER;
	}

	public Enemy getEnemy() {
		return ENEMY;
	}

	//Other methods
	public String Encounter() {
		System.out.print(ENEMY.spawnIntro());
		while(true) {
			if (playerTurn()) {
				System.out.printf("\nYou fled from the battle!");
				return "player fled";
			}
			//necessary because goblin king can kill you with sheer intimidation
			if (!PLAYER.isAlive()) {
				return "defeat";
			}
			if (!ENEMY.isAlive()) {
				victory();
				return "victory";
			}
			System.out.printf("\n\nIt's now the %s's turn.", ENEMY.getName());
			if (ENEMY.fleeCheck()) {
				System.out.printf("\n%s was too hurt and it ran away!", ENEMY.getName());
				return "enemy fled";
			}
			ENEMY.takeTurn(PLAYER);
			if (!PLAYER.isAlive()) {
				return "defeat";
			}
		turn++;			
		}
	}
	
	private String battleStatus() {
		return String.format("\n\n\n[ Round %d ]\n[ Turn %d ]\n[ %s | HP: %d/%d | MP: %d/%d ]\t[ %s | HP: %d/%d | MP: %d/%d ]\n", Game.getRounds(), turn,
				PLAYER.getName(), PLAYER.getHP(), PLAYER.getMaxHP(), PLAYER.getMP(), PLAYER.getMaxMP(),
				ENEMY.getName(), ENEMY.getHP(), ENEMY.getMaxHP(), ENEMY.getMP(), ENEMY.getMaxMP());
	}
	
	private boolean playerTurn() {
		while(true) {
			System.out.print(battleStatus());
			String bossHint = ENEMY.getPhaseHint();
			if (bossHint != null) {
				System.out.print("\n>> " + bossHint);
			}
			System.out.println("\nIt's now your turn.");
			System.out.println("\n1. Attack 2. Skills 3. Items 4. Shop 5. Shoot 6. Escape 7. Idle");
			System.out.print("Enter action (1-7): ");
			switch (input.nextLine().trim()) {
				case "1":
					ENEMY.checkMeleeAtk(PLAYER);
					if (PLAYER.isAlive()) {
						PLAYER.attack(ENEMY);
					}
					return false;
				case "2":
					if (useSkill()) {
						return false;
					}
					break;
					
				case "3":
					if (useItem()) {
						return false;
					}
					break;
					
				case "4":
					Shop.openShop(PLAYER, input);
					break;
				case "5":
					if (!PLAYER.hasRangedWeapon()) {
						System.out.println("\nYou don't have a ranged weapon! Buy one in the shop (4).");
						break;
					}
					String shootBlocked = ENEMY.shootBlockedMessage();
					if (shootBlocked != null) {
						System.out.println(shootBlocked);
						break;
					}
					PLAYER.shoot(ENEMY);
					return false;
				case "6":
					String escapeBlocked = ENEMY.escapeBlockedMessage();
					if (escapeBlocked != null) {
						System.out.println(escapeBlocked);
						break;
					}
					System.out.print("\nYou ran away from the battle, coward!");
					return true;
				case "7":
					System.out.print("\nYou idled around.");
					return false;
				default:
					System.out.print("\nEnter a valid selection.");
					break;
			}								
		}
	}
	
	private boolean useSkill() {
		ArrayList<Skill> skills = PLAYER.getSkills();
		for (int i = 0; i < skills.size(); i++) {
			System.out.printf("\n%d. %s [Power: %d | Cost: %d MP]",
					i + 1, skills.get(i).getName(), skills.get(i).getPower(), skills.get(i).getCost());
		}
		System.out.print("\nChoose a skill: ");
		int choice = readInt(0, skills.size()) - 1; 
		if (choice >= 0 && choice < skills.size() && skills.get(choice).canCast(PLAYER)) {
			String skillBlocked = ENEMY.skillBlockedMessage(skills.get(choice));
			if (skillBlocked != null) {
				System.out.println(skillBlocked);
				return false;
			}
			skills.get(choice).use(PLAYER, ENEMY);
			return true;
		}
		else {
			System.out.println("\nInvalid choice or not enough MP!");
			return false;
		}	
	}
	
	private boolean useItem() {
		Inventory inv = PLAYER.getInventory();
		if(inv.invEmpty()) {
			System.out.print("\nInventory is empty.");
			return false;
		}
		List<ItemStack> stacks = inv.getStacks();
		for (int i=0; i<stacks.size(); i++) {
			System.out.printf("\n%d. %s",i+1, stacks.get(i));
		}
		System.out.print("\n\nSelect an item to use. (0 to return): ");
		int select = readInt(0, stacks.size()); 
		if (select == 0) {
			System.out.print("\nInventory Closed.");
			return false;
			
		} else if(select>=1 && select <= stacks.size()) {
			Item item = stacks.get(select-1).getItem();
			if (!item.canUse(PLAYER)) {  
    			System.out.print("\nYou are already full. " + item.getName() + " was not used.");
   				 return false;   // terminates early so the item never gets used
				 }
			item.use(PLAYER);
			inv.remove(item);
			return false;
			
		} else {
			System.out.println("\nInvalid Selection.");
			return false;
		}		
	}

	// loops until the player enters whole num within range
	private int readInt(int min, int max) {
    while (true) {
        try {
            int value = Integer.parseInt(input.nextLine().trim());
            if (value >= min && value <= max) {
                return value;
            }
        }
        catch (NumberFormatException e) {
            // anything thats not a num will receive error message         
			}
        System.out.print("\nEnter a number from " + min + " to " + max + ": ");
    }
}

	private void victory() {
		if (!ENEMY.isBossFight()) {
			System.out.printf("\n\nYou killed the %s!", ENEMY.getName());
			int droppedGold = rng.nextInt(1, 6) + Game.getWins();
			PLAYER.addGold(droppedGold);
			System.out.printf("\n%s dropped %d gold!", ENEMY.getName(), droppedGold);			
		}
		else {
			System.out.print("\n*** The Goblin King falls! The dungeon grants you additional reward! ***");
			int droppedGold = rng.nextInt(15, 21) + (5 * Game.getWins());
			PLAYER.addGold(droppedGold);
			System.out.printf("\n%s dropped %d gold!", ENEMY.getName(), droppedGold);			
		}
		System.out.printf("\n%s regenerated some HP and MP!", PLAYER.getName());
		PLAYER.victoryRegen();
		System.out.println();
		PLAYER.pickUp(ENEMY.dropLoot());
	}
}
