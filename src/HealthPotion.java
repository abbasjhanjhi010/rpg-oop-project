
public class HealthPotion extends Item{
	private static final int AMOUNT = 30;
	private static final int PRICE = Shop.priceScale(2);
	
	public HealthPotion() {
		super("Health Potion", "Restores " + AMOUNT + "HP" , PRICE);
	}
	
	@Override
	public void use(Player user) {
		System.out.printf("\n%s used %s", user.getName(), getName());
		user.healHP(AMOUNT);
	}
}
