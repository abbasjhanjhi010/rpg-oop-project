
public class ManaPotion extends Item {
	//Attributes
	private static final int AMOUNT = 20;
	private static final int PRICE = Item.priceScale(2);
	
	//Constructor
	public ManaPotion() {
		super("Mana Potion", "Restores " + AMOUNT + "MP" , PRICE);
	}
	
	//Getter
	public int getAmount() {
		return AMOUNT;
	}
	

	// replace item version for mana
	@Override
	public boolean canUse(Player user) {
    	// HP can overheal to 120% of max (same cap as healHP).
    	// true = can heal, false = reached maximum cap limit
    return user.getMP() < (int) (user.getMaxMP() * 1.2);
}
	//Other methods
	@Override
	public void use(Player user) {
		System.out.printf("\n%s used %s", user.getName(), getName());
		user.healMP(AMOUNT);
	}
}