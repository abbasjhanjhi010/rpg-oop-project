
public class ManaPotion extends Item {
	private static final int AMOUNT = 20;
	private static final int PRICE = 2;
	
	public ManaPotion() {
		super("Mana Potion", "Restores " + AMOUNT + "MP" , PRICE);
	}

	@Override
	public void use(Combatant user) {
		System.out.printf("\n%s used %s", user.getName(), getName());
		user.healMP(AMOUNT);
	}
}