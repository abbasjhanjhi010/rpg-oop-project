import java.util.Scanner;

public class Game {
	//Attributes
	public static int wins = 0;
	public static int bossDefeats = 0;
	public static int rounds = 0;
	
	//Main method
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		System.out.printf("You find yourself in the outskirts of town, alone in the Great Forest."
				+ "\nRumour has it that a mysterious dungeon full of treasures lies at the centre of the forest. None has ever returned from that forsaken place. "
				+ "\nOverwhelmed by endless debt, you decided to head out for the dungeon in hopes of finally getting out of debt."
				+ "\nKnowing this may be the last time you ever see your family, you quitely headed for the dungeon in the dead of night."
				+ "\nAfter walking for what felt like ages, you finally see the dungron at daybreak.");
		Player player = createPlayer(input);
		System.out.print("\nThe ground shakes as the dungeon door opens. Bracing yourself for the worse, you enter the dungron. "
				+ "\nThe door slam shuts behind you! You start hearing multiple footstep sound coming from all around you. You fear the worse has come."
				+ "\nSoon, you find yourself fighting something otherworldly...");
		while(player.isAlive()) {
			++rounds;
			Enemy enemy = Enemy.spawn(wins);
			Battle battle = new Battle(player, enemy, input);			
			if (battle.Encounter().equals("victory")) {
				wins++;
				if (enemy.isBossFight()) {
					bossDefeats++;
				}
			}
		}
		System.out.print("\n\n\nThe world around you starts to go black. You start to lose feelings to your body. Soon you fell limp on the cold dungeon ground..."
				+ "\nYou feel tired, wanting to close your eyes. Memories of your life starts flashing as you regret stepping foor inside this place."
				+ "\nBut alas. What's done has been done. You can only hope that your family will be in a better place without you now.");
        System.out.printf("\n\n%s has fallen.", player.getName());
        System.out.printf("\n\nGame Over! You have achieved a total of %d victories and defeated %d Goblin Kings on difficulty level %d! Thanks for playing!",
                wins, bossDefeats, Combatant.getDifficulty());				
        input.close();
	}
	
	//Getter/Setter
	public static int getBossDefeats() {
		return bossDefeats;
	}

	public static void setBossDefeats(int bossDefeats) {
		Game.bossDefeats = bossDefeats;
	}
	
	public static int getWins() {
		return wins;
	}
	
	public static void setWins(int wins) {
		Game.wins = wins;
	}
	
	public static int getRounds() {
		return rounds;
	}
	
	public static void setRounds(int rounds) {
		Game.rounds = rounds;
	}

	//Other methods
    private static Player createPlayer(Scanner input) {
    	String name = "";
    	while (name.isBlank() || name.length() > 25) {
    		System.out.println("\nA stone scripture greets you. The door may only open for the truthful.");
    		System.out.println("What is your name?");
    		name = input.nextLine().trim();
    		if (name.isBlank()) {
    			System.out.print("\nLies! That is not your true name! (you entered a blank name)");
    		}
			else if (name.length() > 25) { 
				System.out.print("\nNah, I don't care about your grandfather, just give me YOUR name. (your name exceeded 25 chracters)");
			}
    	}
    	
    	Player player = null;
    	while(player == null) {
    		System.out.print("\nThe stone scripture changes.");
    		System.out.print("\n1.Adventurer\n2.Mage\n3.Barbarian\n4.Noob");
    		System.out.println("\nWhat is your class?");    		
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
    			default:
    				System.out.println("\nOnly 1-3 are valid inputs.");
    				break;
    		}
    	}

		final int maxDifficulty = 3;  // caps the difficulty level at 3, making it parallel to easy, medium and hard settings
		int diff = 0;
		while (diff < 1 || diff > maxDifficulty) {
    		System.out.print("The stone scripture changes, asking one final question.");
    		System.out.print("\nEach level of difficulty increases enemy HP and damage by 30% and shop prices by 20%.");
    		System.out.println("\nChoose your difficulty (1-" + maxDifficulty + ").");
    		try {
       		 diff = Integer.parseInt(input.nextLine().trim());
       		 if (diff < 1 || diff > maxDifficulty) {
            System.out.println("\nPlease enter a number from 1 to " + maxDifficulty + ".");
        		}
    			}
   		 catch (NumberFormatException e) {
        	System.out.println("\nPlease enter a number from 1 to " + maxDifficulty + ".");
  		  }
		}
    }
    catch (NumberFormatException e) { //exception handling for negative numbers
        System.out.println("\nPlease enter a number from 1 to " + maxDifficulty + ", negative numbers are not accepted.");
    }
		}
		Combatant.setDifficulty(diff);
		return player;
	}
}