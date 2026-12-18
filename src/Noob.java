
public class Noob extends Player{
	
	public Noob(String name) {
		super(name, 99999, 99999, 99999);
		addSkill(new Fireball());
		addSkill(new Heal());
	}
	
	@Override
	public void victoryRegen() {
		healHP(99999);
		healMP(99999);
	}
	
	@Override
	public double skillMulti() {
		return 99999.0;
	}
	
	@Override
	public double defMulti() {
		return 0.01;
	}
}
