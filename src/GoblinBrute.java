//more hp, has a chance to deal x2 dmg

import java.util.Random;

public class GoblinBrute extends Enemy {
	Random rng = new Random();
	
	public GoblinBrute() {
		super("Goblin Brute", 45, 0, 7, 65);
	}
	
	@Override
	protected int fleeChance() {
		return 1;
	}
	
	@Override
	protected double fleeThreshold() {
		return 0.25;
	}
	
	@Override
	public void attack(Combatant target) {
		if (40 > rng.nextInt(100)) {
			System.out.printf("\n%s smashes with overwhleming force!", getName());
			target.takeDMG(getDamage() * 2);
		}
		else {
			super.attack(target);
		}
	}
}