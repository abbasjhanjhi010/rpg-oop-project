import java.util.Random;

public class Barbarian extends Player{
	private static final Random rng = new Random();	
	
	public Barbarian(String name) {
		super(name, 120, 30, 11);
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
		return 0.7;
	}
	
	@Override
	public double defMulti() {
		return 0.7;
	}
}
