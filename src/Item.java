
import java.util.Random;
public abstract class Item {
	//Attributes
	private final String name;
	private final String description;
	private final int price;
	private static final Random rng = new Random();
	
	//Constructor
	protected Item (String name, String description, int price) {
		this.name = name;
		this.description = description;
		this.price = price;
	}
	
	//Getter
	public String getName() {
		return name;
	}

	public String getDescription() {
		return description;
	}

	public int getPrice() {
		return price;
	}

	boolean canUse(PLayer Use){

	} 
	
	//Other methods
	public static Item randomLoot() {
		int roll = rng.nextInt(100);
		if (roll<40) {
			return new HealthPotion();
		}
		else {
			return new ManaPotion();
		}
	}
	
	public abstract void use(Player user);	
			// defaults to true, but gets overridden when a rule is required
			public boolean canUse(Player user) {
   	 			return true;
			}
			
	@Override
	public String toString() {
		return name + " - " + description;
	}
	
    public static int priceScale(int basePrice) {
    	return (int) Math.round(basePrice + (basePrice * 0.2 * (Combatant.getDifficulty() - 1)));
    }
}
