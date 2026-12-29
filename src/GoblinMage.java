//able to use fireball
import java.util.ArrayList;
import java.util.Random;

public class GoblinMage extends Enemy {
	Random rng = new Random();
	
	public GoblinMage() {
		super("Goblin Mage", 25, 50, 3, 50);
		addSkill(new Fireball());
	}
	
	@Override
	protected double fleeThreshold() {
		return 0.4;
	}
	
	@Override
	public double skillMulti() {
		return 1 + 0.1 * getDifficulty();
	}
	
	@Override
	public void takeTurn(Player target) {
		ArrayList<Skill> skills = getSkills();					
		if (8 > rng.nextInt(10)) {
			int choice = rng.nextInt(skills.size());
			Skill s = skills.get(choice);
			if (s.canCast(this)) {
				s.use(this, target);
			}
			else {
				System.out.printf("\n%s tried to cast %s but failed!", getName(), s.getName());
			}
		}
		else {
			attack(target);
		}
		
		if (4 > rng.nextInt(10)) {
			healMP(rng.nextInt(8,16));
		}
	}
}