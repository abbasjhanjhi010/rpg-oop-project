
public class ManaPotion extends Item {
	//Attributes
	private static final int AMOUNT = 20;
	private static final int PRICE = Shop.priceScale(2);
	
	//Constructor
	public ManaPotion() {
		super("Mana Potion", "Restores " + AMOUNT + "MP" , PRICE);
	}
	
	//Getter
	public int getAmount() {
		return AMOUNT;
	}
	
	//Other methods
	@Override
	public void use(Player user) {
		System.out.printf("\n%s used %s", user.getName(), getName());
		user.healMP(AMOUNT);
	}
}