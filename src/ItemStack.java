
public class ItemStack {
	//Attributes
	private final Item item;
	private int quantity;

	//Constructor
	public ItemStack(Item item, int quantity) {
		this.item = item;
		this.quantity = quantity;
	}
	
	//Getter
	public Item getItem() {
		return item;
	}

	public int getQuantity() {
		return quantity;
	}

	//Other methods
	public void increase() {
		quantity++;
	}

	public void decrease() {
		quantity--;
	}

	@Override
	public String toString() {
		return item + " x" + quantity;
	}
}