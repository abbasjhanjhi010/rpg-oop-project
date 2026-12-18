import java.util.Scanner;

public class Game {
	public static int wins = 0;
	
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		Player player = createPlayer(input);
		
		while(player.isAlive()) {
			Enemy enemy = Enemy.spawn(wins);
			Battle battle = new Battle(player, enemy, input);			
			if(battle.Encounter().equals("victory")) {
				wins++;
			}
		}
        System.out.printf("\n\n%s has fallen.", player.getName());
        System.out.printf("\nGame Over! You have achieved a total of %d victories on %d times difficulty! Thanks for playing!",
                wins, Combatant.getDifficulty());				
        input.close();
	}
	
    private static Player createPlayer(Scanner input) {
    	String name = "";
    	while (name.isBlank()) {
    		System.out.print("Enter your name: ");
    		name = input.nextLine().trim();
    		if (name.isBlank()) {
    			System.out.print("\nName cannot be blank.");
    		}
    	}
    	
    	Player player = null;
    	while(player == null) {
    		System.out.print("\n1.Adventurer\n2.Mage\n3.Barbarian\n4.Noob\nChoose a class: ");
    		switch (input.nextLine().trim()) {
    			case "1":
    				player = new Adventurer(name);
    				break;
    			case "2":
    				player = new Mage(name);
    				break;
    			case "3":
    				player = new Barbarian(name);
    				break;
    			case "4":
    				player = new Noob(name);
    				break;
    			default:
    				System.out.println("\nEnter 1, 2, 3 only.");
    				break;
    		}
    	}

		int diff = 0;
		while (diff < 1) {
			System.out.print("\nEnter difficulty multiplier: ");
			try {
				diff = Integer.parseInt(input.nextLine().trim());
			}
			catch (NumberFormatException e) {
				System.out.printf("\n%s", e.getMessage());
			}
		}
		Combatant.setDifficulty(diff);
		return player;
	}
}