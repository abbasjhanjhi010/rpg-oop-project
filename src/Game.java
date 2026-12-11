import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Game {
	
	//Weapons
	public static Weapons Sword = new Weapons("Iron Sword", 10, 3);
	public static Weapons Axe = new Weapons("Steel Axe", 15, 4);
	public static Weapons Bow = new Weapons("Long Bow", 12, 5);

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		String userIN;
		int turn = 1;
		int wins = 0;
		boolean running = true;
		boolean loop = true;
		Player p1 = null;
		Random rng = new Random();
		
		

		
		while(running) {
			//creating player character
			while(p1 == null) {
				System.out.print("Enter the player name: ");
				userIN = input.nextLine();
				try {
					p1 = new Adventurer(userIN);
				} catch (IllegalArgumentException e) {
					System.out.println(e.getMessage());
				}
			}
			System.out.println("\nCharacter " + p1.getName() + " successfully created.");
			System.out.print("\nEnter difficulty multiplier: ");
			p1.setDifficulty(Integer.parseInt(input.nextLine()));
			
			//game logic

			while (p1.isAlive()) {
				boolean fled = false;
				//creating enemy
				Enemy e1 = Enemy.spawn();
				System.out.printf("\nYou encountered enemy %s", e1.getName());	
				
				while(p1.isAlive() && e1.isAlive() && !fled) {
					//battle status
					System.out.printf("\n\n[ Turn %d ]\n[ %s | HP: %d/%d | MP: %d/%d ]\t[ %s | HP: %d/%d | MP: %d/%d ]\n", turn,
							p1.getName(), p1.getHP(), p1.getMaxHP(), p1.getMP(), p1.getMaxMP(),
							e1.getName(), e1.getHP(), e1.getMaxHP(), e1.getMP(), e1.getMaxMP());
					
					//player turn
					loop = true;
					while(loop) {
						System.out.println("\nIt's now your turn.");
						System.out.println("\n1. Attack 2. Skills 3. Items 4. Escape 6. Shop");
						System.out.print("Enter action (1-6): ");
						userIN = input.next();
						switch (userIN) {
							case "1":
								p1.attack(e1);
								loop = false;
								break;
							case "2":
								ArrayList<Skill> skills = p1.getSkills();
								for (int i = 0; i < skills.size(); i++) {
									System.out.printf("\n%d. %s [Power: %d | Cost: %d MP]",
											i + 1, skills.get(i).getName(), skills.get(i).getPower(), skills.get(i).getCost());
								}
								System.out.print("\n\nChoose a skill: ");
								int choice = input.nextInt() - 1;
								if (choice >= 0 && choice < skills.size() && skills.get(choice).canCast(p1)) {
									skills.get(choice).use(p1, e1);
									loop = false;
								}
								else {
									System.out.println("\nInvalid choice or not enough MP!");
								}
								break;
								
							case "3":
								Inventory inv = p1.getInventory();
								if(inv.invEmpty()) {
									System.out.println("\nInventory is empty.");
									break;
								}
								List<ItemStack> stacks = inv.getStacks();
								for (int i=0; i<stacks.size(); i++) {
									System.out.printf("\n%d. %s",i+1, stacks.get(i));
								}
								System.out.print("\n\nSelect an item to use. (0 to return): ");
								int select = input.nextInt();
								if (select == 0) {
									System.out.println("\nInventory Closed.");
									
								} else if(select>=1 && select <= stacks.size()) {
									Item item = stacks.get(select-1).getItem();
									item.use(p1);
									inv.remove(item);
									loop = false;
									
								} else {
									System.out.println("\nInvalid Selection.");
								}
								break;
								
							case "4":
								fled = true;
								loop = false;
								break;
							case "5":
								System.out.print("\nYou did nothing.");
								loop = false;
								break;
							case "6":
								Shop.openShop(p1, input);
							default:
								System.out.print("\nEnter a valid selection.");
								break;
						}					
					}
					
					if (fled) {
						System.out.println("You fled from the battle! Coward!");
						continue;
					}
					
					//check HP
					if (!e1.isAlive()) {
						System.out.printf("\nYou killed %s!", e1.getName());
						wins += 1;
						turn = 1;
						System.out.println("\nYou regenerated additional HP and MP!");
						p1.healHP(rng.nextInt(1,11));
						p1.healMP(rng.nextInt(1,11));
						p1.pickUp(e1.dropLoot());
						int droppedGold = rng.nextInt(1, 6);
						Gold.goldAmount += droppedGold;
						System.out.printf("\n%s dropped %d gold!", e1.getName(), droppedGold);
						break;
					}	
					
					//enemy turn
					System.out.printf("\n\nIt's now %s's turn.", e1.getName());
					ArrayList<Skill> skills = e1.getSkills();					
					if (rng.nextInt(10) >=8 && !skills.isEmpty()) {
						int choice = rng.nextInt(skills.size());
						Skill s = skills.get(choice);
						if (s.canCast(e1)) {
							s.use(e1, p1);
						}
						else {
							System.out.printf("\n%s tried to cast %s but failed!", e1.getName(), s.getName());
						}
					}
					else {
						e1.attack(p1);
					}
					turn += 1;
				}
			}
			
			//ending game
			System.out.printf("\n%s has fallen.", p1.getName());
			System.out.printf("\nGame Over! You have achieved a total of %d victories on %d times difficulty! Thanks for playing!",
					wins, p1.getDifficulty());
			running = false;
			}
		input.close();
	}
}


