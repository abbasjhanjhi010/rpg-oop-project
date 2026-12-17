import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Shop {
    public static ManaPotion manaPotion = new ManaPotion();
    public static HealthPotion healthPotion = new HealthPotion();

    public static void openShop(Player p1, Scanner input) {
        Random rng = new Random();
        // abbas start
        // each visit offers one random melee weapon and one random ranged weapon
        Weapons[] meleeStk = { Game.Sword, Game.Axe };
        Weapons[] rangedStk = { Game.Bow, Game.Crossbow };
        Weapons meleeOffer = meleeStk[rng.nextInt(meleeStk.length)];
        Weapons rangedOffer = rangedStk[rng.nextInt(rangedStk.length)];
        // abbas end
        int potionRng = rng.nextInt(2);
        int potionPrice = 0;

        while (true) {
            System.out.println("--------------------------------------");
            System.out.println("Welcome to the Shop! (Gold: " + Gold.goldAmount + ")");
            System.out.println("--------------------------------------");

            // abbas start
            System.out.println("1. " + meleeOffer.getWeaponName() + " (Melee) - Power: " + meleeOffer.getWeaponPower() + " - Price: " + meleeOffer.getWeaponPrice());
            System.out.println("2. " + rangedOffer.getWeaponName() + " (Ranged) - Power: " + rangedOffer.getWeaponPower() + " - Price: " + rangedOffer.getWeaponPrice());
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
                    buyWeapon(p1, meleeOffer);
                } else if (choice == 2) {
                    buyWeapon(p1, rangedOffer);
                } else if (choice == 3) {
                // abbas end
                    if (Gold.goldAmount >= potionPrice) {
                        Item potion;
                        if (potionRng == 0) {
                            potion = new ManaPotion();
                        } else {
                            potion = new HealthPotion();
                        }

                        if (p1.getInventory().add(potion)) {
                            Gold.goldAmount -= potionPrice;
                            System.out.println("Purchased " + potion.getName() + "!\n");
                        } else {
                            System.out.println("Inventory full!\n");
                        }
                    } else {
                        System.out.println("Not enough gold.\n");
                    }
                // abbas start
                } else if (choice == 4) {
                // abbas end
                    Inventory inv = p1.getInventory();
                    while (true) {
                        if (inv.invEmpty()) {
                            System.out.println("Nothing to sell!\n");
                            break;
                        }
                        List<ItemStack> stacks = inv.getStacks();
                        System.out.println("\n--- Your Items (Gold: " + Gold.goldAmount + ") ---");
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
                                Gold.goldAmount += sellPrice;
                                System.out.println("Sold " + item.getName() + " for " + sellPrice + " gold!");
                            } else {
                                System.out.println("Invalid selection.");
                            }
                        } else {
                            System.out.println("Enter a number.");
                            input.nextLine();
                        }
                    }
                // abbas start
                } else if (choice == 5) {
                // abbas end
                    System.out.println("Exiting shop...\n");
                    break;
                } else {
                    // abbas start
                    System.out.println("Enter 1-5.\n");
                    // abbas end
                }
            } else {
                System.out.println("Enter a number.\n");
                input.nextLine();
            }
        }
    }

    // abbas start
    private static void buyWeapon(Player p1, Weapons weapon) {
        if (Gold.goldAmount < weapon.getWeaponPrice()) {
            System.out.println("Not enough gold.\n");
            return;
        }
        Gold.goldAmount -= weapon.getWeaponPrice();
        p1.setWeapon(weapon);
        if (weapon.isRanged()) {
            System.out.println("Ranged weapon equipped! Use 7. Shoot in battle.\n");
        } else {
            System.out.println("Weapon equipped!\n");
        }
    }
    // abbas end
}
