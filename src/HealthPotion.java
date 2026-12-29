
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

	//Other methods
	@Override
	public void use(Player user) {
		System.out.printf("\n%s used %s", user.getName(), getName());
		user.healHP(AMOUNT);
	}
}
