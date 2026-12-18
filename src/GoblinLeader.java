//redundant class?
//if yall got any ideas for this class then feel free to change it
//else just remove it ig

public class GoblinLeader extends Enemy {
	public GoblinLeader() {
		super("Goblin Leader", 32, 20, 5, 80);
		addSkill(new Heal());
	}
}