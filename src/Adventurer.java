
public class Adventurer extends Player{
	public Adventurer(String name) {
		super(name, 100, 60, 7);
		addSkill(new Fireball());
		addSkill(new Heal());
	}
}
