//has a chance to dodge your attack and flee

import java.util.Random;

public class GoblinScout extends Enemy {
	Random rng = new Random();
	
	public GoblinScout() {
		super("Goblin Scout", 18, 0, 9);
	}
	
	@Override
	protected int fleeChance() {
		return 6;
	}
	
	@Override
	protected double fleeThreshold() {
		return 0.7;
	}
	
	@Override
	public void takeDMG(int damage) {
		if (25 > rng.nextInt(100)) {
			System.out.printf("\n%s dodged your attack!", getName());
		}
		else {
			super.takeDMG(damage);
		}
	}
}