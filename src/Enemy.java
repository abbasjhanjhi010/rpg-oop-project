import java.util.Random;

public class Enemy extends Combatant {
	
	private static final String[] NAMES = {"Goblin", "Goblin Scout", "Goblin Mage", "Goblin Brute", "Goblin Leader"};
	private static final Random rng = new Random();
	private static final int DROP_CHANCE = 40;
	
	protected Enemy(String name, int maxHP, int maxMP, int damage) {
		super(name, maxHP, maxMP, damage);
		addSkill(new Fireball());
		addSkill(new Heal());
	}
	
	public static Enemy spawn() {
		String name = NAMES[rng.nextInt(NAMES.length)];
		return new Enemy(name, 20, 15, 3);
	}
	
	public Item dropLoot() {
		if (rng.nextInt(100)<DROP_CHANCE) {
			return Item.randomLoot();
		}else {
			return null;
		}
	}
}