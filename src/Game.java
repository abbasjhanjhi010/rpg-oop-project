import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Game {
	
	//Weapons
	public static Weapons Sword = new Weapons("Iron Sword", 10, 3);
	public static Weapons Axe = new Weapons("Steel Axe", 15, 4);
	// abbas start
	public static Weapons Bow = new Ranged("Long Bow", 12, 5);
	public static Weapons Crossbow = new Ranged("Crossbow", 17, 6);

	// Number of victories before the Goblin King shows up as the final boss.
	public static final int BOSS_WINS_REQUIRED = 5;
	// abbas end

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		String userIN;
		int turn = 1;
		int wins = 0;
		boolean running = true;
		boolean loop = true;
		// abbas start
		boolean victory = false;
		// abbas end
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

			// abbas start
			while (p1.isAlive() && !victory) {
			// abbas end
				boolean fled = false;
				// abbas start
				//creating enemy (after enough wins, the final boss replaces the random spawn)
				boolean bossFight = wins >= BOSS_WINS_REQUIRED;
				GoblinKing king = bossFight ? new GoblinKing() : null;
				Enemy e1 = bossFight ? king : Enemy.spawn();
				if (bossFight) {
					System.out.println("\n\n*** The Goblin King blocks your path! ***");
					System.out.println("Phase 1: he keeps his distance. Closing in hurts - use a ranged weapon (Shoot).");
					System.out.println("Phase 2: at half health he charges you. He is too close to shoot - fight with Attack.");
					System.out.println("There is no escape, and magic can't hurt him. Visit the shop (6) if you need gear.");
				} else {
					System.out.printf("\nYou encountered enemy %s", e1.getName());
				}
				// abbas end

				while(p1.isAlive() && e1.isAlive() && !fled) {
					//battle status
					System.out.printf("\n\n[ Turn %d ]\n[ %s | HP: %d/%d | MP: %d/%d ]\t[ %s | HP: %d/%d | MP: %d/%d ]\n", turn,
							p1.getName(), p1.getHP(), p1.getMaxHP(), p1.getMP(), p1.getMaxMP(),
							e1.getName(), e1.getHP(), e1.getMaxHP(), e1.getMP(), e1.getMaxMP());
					// abbas start
					if (bossFight) {
						System.out.println(">> " + king.getPhaseHint());
					}
					// abbas end

					//player turn
					loop = true;
					while(loop) {
						System.out.println("\nIt's now your turn.");
						// abbas start
						System.out.println("\n1. Attack 2. Skills 3. Items 4. Escape 6. Shop 7. Shoot");
						System.out.print("Enter action (1-7): ");
						// abbas end
						userIN = input.next();
						switch (userIN) {
							case "1":
								// abbas start
								//in phase 1 of the boss fight, going in for melee costs HP
								if (bossFight && king.rangedPhase()) {
									king.closeCombatWrath(p1);
								}
								if (p1.isAlive()) {
									p1.attack(e1);
								}
								// abbas end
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
									// abbas start
									Skill chosen = skills.get(choice);
									if (bossFight && !chosen.getHeal()) {
										//keeps Fireball from bypassing the sword/ranged-weapon rules
										System.out.println("\nThe Goblin King's aura snuffs out your spell! Use your weapons.");
									} else {
										chosen.use(p1, e1);
										loop = false;
									}
								}
									// abbas end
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
								// abbas start
								if (bossFight) {
									System.out.println("\nThere is no escape from the Goblin King!");
									break;
								}
								// abbas end
								fled = true;
								loop = false;
								break;
							case "5":
								System.out.print("\nYou did nothing.");
								loop = false;
								break;
							case "6":
								Shop.openShop(p1, input);
								// abbas start
								break;
							case "7":
								if (!p1.hasRangedWeapon()) {
									System.out.println("\nYou don't have a ranged weapon! Buy one in the shop (6).");
								} else if (bossFight && !king.rangedPhase()) {
									System.out.println("\nThe Goblin King is too close to shoot! Fight him with Attack.");
								} else {
									p1.shoot(e1);
									loop = false;
								}
								break;
								// abbas end
							default:
								System.out.print("\nEnter a valid selection.");
								break;
						}					
					}
					
					// abbas start
					//the King's close-range strike can finish you off before the enemy turn
					if (!p1.isAlive()) {
						break;
					}
					// abbas end

					if (fled) {
						System.out.println("You fled from the battle! Coward!");
						continue;
					}
					
					//check HP
					if (!e1.isAlive()) {
						System.out.printf("\nYou killed %s!", e1.getName());
						wins += 1;
						// abbas start
						if (bossFight) {
							victory = true;
							break;
						}
						// abbas end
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
			// abbas start
			if (victory) {
				System.out.printf("\n\n*** The Goblin King has fallen! %s is victorious! ***", p1.getName());
			} else {
				System.out.printf("\n%s has fallen.", p1.getName());
			}
			// abbas end
			System.out.printf("\nGame Over! You have achieved a total of %d victories on %d times difficulty! Thanks for playing!",
					wins, p1.getDifficulty());
			running = false;
			}
		input.close();
	}
}


