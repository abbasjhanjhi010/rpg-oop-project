//slightly more HP, significantly lesser MP pool, takes 20% less damage from all sources, deals 30% less skill damage
import java.util.Random;

public class Barbarian extends Player{
	private static final Random rng = new Random();	
	
	public Barbarian(String name) {
		super(name, 150, 50, 13);
		addSkill(new Fireball());
		addSkill(new Heal());
	}
	
	@Override
	public void victoryRegen() {
		healHP(rng.nextInt(5,16));
		healMP(rng.nextInt(1,6));
	}
	
	@Override
	public double skillMulti() {
		return 0.7;
	}
	
	@Override
	public double defMulti() {
		return 0.8;
	}
}
