import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Shop {
	//Attributes
    public static ManaPotion manaPotion = new ManaPotion();
    public static HealthPotion healthPotion = new HealthPotion();
   
	//Other methods
    public static void openShop(Player player, Scanner input) {
        Random rng = new Random();
        // abbas start
        // each visit offers one random melee weapon and one random ranged weapon
        Weapon[] meleeStk = {
        		new Weapon("Iron Sword", 10, priceScale(18)),
        		new Weapon("Steel Axe", 15, priceScale(28))
        };
        Weapon[] rangedStk = {
        		new Ranged("Long Bow", 12, priceScale(23)),
        		new Ranged("Crossbow", 17, priceScale(35))
        };
        Weapon meleeOffer = meleeStk[rng.nextInt(meleeStk.length)];
        Weapon rangedOffer = rangedStk[rng.nextInt(rangedStk.length)];
        // abbas end
        int potionRng = rng.nextInt(2);
        int potionPrice = 0;

        while (true) {
        	System.out.println();
            System.out.println("--------------------------------------");
            System.out.println("Welcome to the Shop! (Gold: " + player.getGold() + ")");
            System.out.println("--------------------------------------");

            // abbas start
            System.out.println("1. " + meleeOffer.getName() + " (Melee) - Power: " + meleeOffer.getPower() + " - Price: " + meleeOffer.getPrice());
            System.out.println("2. " + rangedOffer.getName() + " (Ranged) - Power: " + rangedOffer.getPower() + " - Price: " + rangedOffer.getPrice());
            // abbas end

            // abbas start
            if (potionRng == 0) {
                System.out.println("3. " + manaPotion.getName() + " - Price: " + manaPotion.getPrice());
                potionPrice = manaPotion.getPrice();
            } else if (potionRng == 1) {
                System.out.println("3. " + healthPotion.getName() + " - Price: " + healthPotion.getPrice());
                potionPrice = healthPotion.getPrice();
            }

            System.out.println("4. Sell Item");
            System.out.println("5. Exit Shop");
            System.out.print("Enter your choice (1-5): ");
            // abbas end

            if (input.hasNextInt()) {
                int choice = input.nextInt();
                input.nextLine();

                // abbas start
                if (choice == 1) {
                    buyWeapon(player, meleeOffer);
                } else if (choice == 2) {
                    buyWeapon(player, rangedOffer);
                } else if (choice == 3) {
                // abbas end
                    if (player.getGold() >= potionPrice) {
                        Item potion;
                        if (potionRng == 0) {
                            potion = new ManaPotion();
                        } else {
                            potion = new HealthPotion();
                        }

                        if (player.getInventory().add(potion)) {
                            player.spendGold(potionPrice);
                            System.out.print("\nPurchased " + potion.getName() + "!\n");
                        } else {
                            System.out.print("\nInventory full!\n");
                        }
                    } else {
                        System.out.print("\nNot enough gold.\n");
                    }
                // abbas start
                } else if (choice == 4) {
                // abbas end
                    Inventory inv = player.getInventory();
                    while (true) {
                        if (inv.invEmpty()) {
                            System.out.print("\nNothing to sell!\n");
                            break;
                        }
                        List<ItemStack> stacks = inv.getStacks();
                        System.out.print("\n--- Your Items (Gold: " + player.getGold() + ") ---\n");
                        for (int i = 0; i < stacks.size(); i++) {
                            System.out.println((i + 1) + ". " + stacks.get(i));
                        }
                        System.out.print("Pick item to sell (0 to go back): ");

                        if (input.hasNextInt()) {
                            int sellChoice = input.nextInt();
                            input.nextLine();
                            if (sellChoice == 0) {
                                System.out.println();
                                break;
                            } else if (sellChoice >= 1 && sellChoice <= stacks.size()) {
                                Item item = stacks.get(sellChoice - 1).getItem();
                                int sellPrice = 1;
                                inv.remove(item);
                                player.setGold(player.getGold() + sellPrice);
                                System.out.print("\nSold " + item.getName() + " for " + sellPrice + " gold!\n");
                            } else {
                                System.out.print("\nInvalid selection.\n");
                            }
                        } else {
                            System.out.println("Enter a number.");
                            input.nextLine();
                        }
                    }
                // abbas start
                } else if (choice == 5) {
                // abbas end
                    System.out.print("\nExiting shop...\n");
                    break;
                } else {
                    // abbas start
                    System.out.print("\nEnter 1-5.\n");
                    // abbas end
                }
            } else {
                System.out.print("\nEnter a number.\n");
                input.nextLine();
            }
        }
    }
    
    public static int priceScale(int basePrice) {
    	return (int) Math.round(basePrice + (basePrice * 0.2 * (Combatant.getDifficulty() - 1)));
    }

    // abbas start
    private static void buyWeapon(Player player, Weapon weapon) {
        if (player.getGold() < weapon.getPrice()) {
            System.out.print("\nNot enough gold.\n");
            return;
        }
        player.spendGold(weapon.getPrice());
        player.setWeapon(weapon);
        if (weapon.isRanged()) {
            System.out.print("\nRanged weapon equipped! Use 5. Shoot in battle.\n");
        } else {
            System.out.print("\nWeapon equipped!\n");
        }
    }
    // abbas end
}