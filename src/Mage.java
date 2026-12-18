import java.util.Random;

public class Mage extends Player{
	private static final Random rng = new Random();
	
	public Mage(String name) {
		super(name, 80, 100, 5);
		addSkill(new Fireball());
		addSkill(new Heal());
	}
	
	@Override
	public void victoryRegen() {
		healHP(rng.nextInt(1,6));
		healMP(rng.nextInt(5,11));
	}
	
	@Override
	public double skillMulti() {
		return 1.5;
	}
}
