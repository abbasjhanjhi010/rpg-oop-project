
public class HealthPotion extends Item{
	//Attributes
	private static final int AMOUNT = 30;
	private static final int PRICE = Item.priceScale(2);
	
	//Constructor
	public HealthPotion() {
		super("Health Potion", "Restores " + AMOUNT + "HP" , PRICE);
	}
	
	//Getter
	public int getAmount() {
		return AMOUNT;
	}

	
	// replace item version with a hardcap rule for health potions to only exceeed once for health potions
	@Override
	public boolean canUse(Player user) {
    	// HP can overheal to 120% of max (same cap as healHP).
    	// true = can heal, false = reached maximum cap limit
    	return user.getHP() < (int) (user.getMaxHP() * 1.2);
	}
	
	//Other methods
	@Override
	public void use(Player user) {
		System.out.printf("\n%s used %s", user.getName(), getName());
		user.healHP(AMOUNT);
	}
}
