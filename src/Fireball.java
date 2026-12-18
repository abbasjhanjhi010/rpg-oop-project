
public class Fireball extends Skill{
	
	public Fireball() {
		super("Fireball", 10, 18);
	}
	
	@Override
	protected void skillEffect(Combatant user, Combatant target) {
		target.takeDMG(roll(user));
	}
}

