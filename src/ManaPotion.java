
public class ManaPotion extends Item {
	private static final int AMOUNT = 20;
	
	public ManaPotion() {
		super("Mana Potion", "Restores " + AMOUNT + "MP");
	}

	@Override
	public void use(Combatant user) {
		System.out.printf("\n%s used %s", user.getName(), getName());
		user.healMP(AMOUNT);
	}
}