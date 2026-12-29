
public class Fireball extends Skill{
	//Constructor
	public Fireball() {
		super("Fireball", 15, 28);
	}
	
	//Other methods
	@Override
	protected void skillEffect(Combatant user, Combatant target) {
		target.takeDMG(roll(user));
	}
}

