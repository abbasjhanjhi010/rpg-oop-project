public class GoblinLeader extends Enemy {
	public GoblinLeader() {
		super("Goblin Leader", 32, 20, 5, 80);
		addSkill(new Heal());
	}
}