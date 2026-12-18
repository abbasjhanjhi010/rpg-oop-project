
import java.util.Random;
public abstract class Item {
	private final String name;
	private final String description;
	private final int price;
	private static final Random rng = new Random();
	public abstract void use(Player user);
	
		protected Item (String name, String description, int price) {
			this.name = name;
			this.description = description;
			this.price = price;
		}
		public String getName() {
			return name;
		}
		public String getDescription() {
			return description;
		}
		public int getPrice() {
			return price;
		}
		
		public static Item randomLoot() {
			int roll = rng.nextInt(100);
			if (roll<40) {
				return new HealthPotion();
			}
			else {
				return new ManaPotion();
			}
		}
		
		@Override
		public String toString() {
			return name + " - " + description;
		}
}
