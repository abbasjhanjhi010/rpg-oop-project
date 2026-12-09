
public class HealthPotion extends Item{
	private static final int AMOUNT = 30;
	
	public HealthPotion() {
		super("Health Potion ", "Restores " + AMOUNT + "HP");
	}
	
	@Override
	public void use(Combatant user) {
		System.out.printf("\n%s used %s", user.getName(), getName());
		user.healHP(AMOUNT);
	}
}
