public class GoblinMage extends Enemy {
	public GoblinMage() {
		super("Goblin Mage", 18, 30, 2, 50);
		addSkill(new Fireball());
	}
}