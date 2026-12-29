//significantly less HP, greater MP pool, deals 30% more skill damage
import java.util.Random;

public class Mage extends Player{
	private static final Random rng = new Random();
	
	public Mage(String name) {
		super(name, 80, 150, 6);
		addSkill(new Fireball());
		addSkill(new Heal());
	}
	
	@Override
	public void victoryRegen() {
		healHP(rng.nextInt(3,6));
		healMP(rng.nextInt(10,16));
	}
	
	@Override
	public double skillMulti() {
		return 1.3;
	}
}
