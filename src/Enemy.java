//currently the diff multiplier only affects boss spawn rates and enemy damage, chance it if you want

import java.util.Random;
import java.lang.Math;

public abstract class Enemy extends Combatant {
	
	private static final Random rng = new Random();
	private static final int DEFAULT_DROP_CHANCE = 40;
	private final int dropChance;
	
	protected Enemy(String name, int maxHP, int maxMP, int damage) {
		this(name, maxHP, maxMP, damage, DEFAULT_DROP_CHANCE);
	}
	
	protected Enemy(String name, int maxHP, int maxMP, int damage, int dropChance) {
		maxHP += progressScale(maxHP);
		damage += progressScale(maxHP);
		super(name, maxHP, maxMP, damage);
		this.dropChance = dropChance;
	}
	
	private static int progressScale(int base) {
		return (int) Math.round(base * 0.3 * (getDifficulty() - 1) + 0.5 * Game.getWins() + 0.02 * (Game.getRounds() - 1));
	}
	
	protected int fleeChance() {
		return 3;
	}
	
	protected double fleeThreshold() {
		return 0.3;
	}
	
	public void takeTurn(Player target) {
		attack(target);
	}
	
	public boolean fleeCheck() {
		if (this.getHP() <= this.getMaxHP() * fleeThreshold()) {
			if (fleeChance() > rng.nextInt(10)) {
				return true;
			}
		}
		return false;
	}
	
	public boolean isBossFight() {
		return false;
	}
	
	public String spawnIntro() {
		return String.format("\n\nYou encountered a %s!", getName());
	}
	
	public String getPhaseHint() {
		return null;
	}
	
	public String escapeBlockedMessage() {
		return null;
	}
	
	public String skillBlockedMessage(Skill skill) {
		return null;
	}
	
	public String shootBlockedMessage() {
		return null;
	}
	
	//checks whether player can use melee attack, overridden in Goblin King
	public void checkMeleeAtk(Player player) {}
	
	private static boolean spawnBoss(int wins) {
		int bossSpawnCap = 40 + (10 * getDifficulty());
		int bossSpawnDiff = Math.round(10 + wins * getDifficulty());
		int chance = Math.min(bossSpawnCap, bossSpawnDiff);
		if ((wins > 4) && (chance > rng.nextInt(100))) {
			return true;
		}
		else {
			return false;
		}
	}
	
	public static Enemy spawn(int wins) {
		if (spawnBoss(wins)) {
			return new GoblinKing();
		}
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
