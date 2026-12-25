
public class Fireball extends Skill{
	
	public Fireball() {
		super("Fireball", 15, 28);
	}
	
	@Override
	protected void skillEffect(Combatant user, Combatant target) {
		target.takeDMG(roll(user));
	}
}

