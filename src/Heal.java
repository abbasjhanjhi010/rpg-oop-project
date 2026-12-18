
public class Heal extends Skill{
	
	public Heal() {
		super("Heal", 15, 10);
	}
	
	@Override
	protected void skillEffect(Combatant user, Combatant target) {
		user.healHP(getPower());
	}
	
	@Override
	public boolean isOffensive() {
		return false;
	}
}
