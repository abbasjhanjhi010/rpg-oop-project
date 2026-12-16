import java.util.Random;

public class Enemy extends Combatant {
	
	private static final Random rng = new Random();
	private static final int DEFAULT_DROP_CHANCE = 40;
	private final int dropChance;
	
	protected Enemy(String name, int maxHP, int maxMP, int damage) {
		this(name, maxHP, maxMP, damage, DEFAULT_DROP_CHANCE);
	}
	
	protected Enemy(String name, int maxHP, int maxMP, int damage, int dropChance) {
		super(name, maxHP, maxMP, damage);
		this.dropChance = dropChance;
	}
	
	public static Enemy spawn() {
		int roll = rng.nextInt(100);
		if (roll < 35) {
			return new Goblin();
		} else if (roll < 60) {
			return new GoblinScout();
		} else if (roll < 80) {
			return new GoblinMage();
		} else if (roll < 93) {
			return new GoblinBrute();
		} else {
			return new GoblinLeader();
		}
	}
	
	public Item dropLoot() {
		if (rng.nextInt(100) < dropChance) {
			return Item.randomLoot();
		}else {
			return null;
		}
	}
}