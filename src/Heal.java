
public class Heal extends Skill{
	//Constructor
	public Heal() {
		super("Heal", 20, 30);
	}
	
	//Other methods
	@Override
	protected void skillEffect(Combatant user, Combatant target) {
		user.healHP(getPower());
	}
	
	@Override
	public boolean isOffensive() {
		return false;
	}
}
