
public class ItemStack {
	private final Item item;
	private int quantity;

	public ItemStack(Item item, int quantity) {
		this.item = item;
		this.quantity = quantity;
	}

	public Item getItem() {
		return item;
	}

	public int getQuantity() {
		return quantity;
	}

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