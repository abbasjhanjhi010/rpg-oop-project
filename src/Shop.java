import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Shop {
    public static ManaPotion manaPotion = new ManaPotion();
    public static HealthPotion healthPotion = new HealthPotion();

    public static void openShop(Player p1, Scanner input) {
        Random rng = new Random();
        int weaponRng = rng.nextInt(3);
        int potionRng = rng.nextInt(2);
        int weaponPrice = 0;
        int potionPrice = 0;

        while (true) {
            System.out.println("--------------------------------------");
            System.out.println("Welcome to the Shop! (Gold: " + Gold.goldAmount + ")");
            System.out.println("--------------------------------------");

            if (weaponRng == 0) {
                System.out.println("1. " + Game.Sword.getWeaponName() + " - Power: " + Game.Sword.getWeaponPower() + " - Price: " + Game.Sword.getWeaponPrice());
                weaponPrice = Game.Sword.getWeaponPrice();
            } else if (weaponRng == 1) {
                System.out.println("1. " + Game.Axe.getWeaponName() + " - Power: " + Game.Axe.getWeaponPower() + " - Price: " + Game.Axe.getWeaponPrice());
                weaponPrice = Game.Axe.getWeaponPrice();
            } else if (weaponRng == 2) {
                System.out.println("1. " + Game.Bow.getWeaponName() + " - Power: " + Game.Bow.getWeaponPower() + " - Price: " + Game.Bow.getWeaponPrice());
                weaponPrice = Game.Bow.getWeaponPrice();
            }

            if (potionRng == 0) {
                System.out.println("2. " + manaPotion.getName() + " - Price: " + manaPotion.getPrice());
                potionPrice = manaPotion.getPrice();
            } else if (potionRng == 1) {
                System.out.println("2. " + healthPotion.getName() + " - Price: " + healthPotion.getPrice());
                potionPrice = healthPotion.getPrice();
            }

            System.out.println("3. Sell Item");
            System.out.println("4. Exit Shop");
            System.out.print("Enter your choice (1-4): ");

            if (input.hasNextInt()) {
                int choice = input.nextInt();
                input.nextLine();

                if (choice == 1) {
                    if (Gold.goldAmount >= weaponPrice) {
                        Gold.goldAmount -= weaponPrice;
                        if (weaponRng == 0) p1.setWeapon(Game.Sword);
                        else if (weaponRng == 1) p1.setWeapon(Game.Axe);
                        else p1.setWeapon(Game.Bow);
                        System.out.println("Weapon equipped!\n");
                    } else {
                        System.out.println("Not enough gold.\n");
                    }
                } else if (choice == 2) {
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
                } else if (choice == 3) {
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
                } else if (choice == 4) {
                    System.out.println("Exiting shop...\n");
                    break;
                } else {
                    System.out.println("Enter 1-4.\n");
                }
            } else {
                System.out.println("Enter a number.\n");
                input.nextLine();
            }
        }
    }
}