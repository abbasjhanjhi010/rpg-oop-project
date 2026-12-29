import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

public class Inventory {
	//Attributes
	public static final int MAX_ITEMS = 8;
	private final ArrayList<ItemStack> stacks = new ArrayList<ItemStack>();
	
	//Getter
	public List<ItemStack> getStacks() {
		return Collections.unmodifiableList(stacks);
	}	
	
	public static int getMaxItems() {
		return MAX_ITEMS;
	}

	//Other methods
	public boolean add(Item item) {
		if (item == null|| getTotalItems()>=MAX_ITEMS) {
			return false;
		}
		ItemStack stack = findStack(item);
		if (stack != null) {
			stack.increase();
		}
		else {
			stacks.add(new ItemStack(item, 1));
		}
		return true;
	}
	
	public boolean remove(Item item) {
		ItemStack stack = findStack(item);
		if (stack == null) {
			return false;
		}
		stack.decrease();
		if (stack.getQuantity() == 0) {
			stacks.remove(stack);
		}
		return true;
	}
	
	public boolean invEmpty() {
		return stacks.isEmpty();
	}
	
	public int size() {
		return stacks.size();
	}
	
	private ItemStack findStack(Item item) {
		for (ItemStack stack : stacks) {
			if (stack.getItem().getName().equals(item.getName())) {
				return stack;
			}
		}
		return null;
	}
	
	private int getTotalItems() {
		int total =0;
		for (ItemStack stack:stacks) {
			total += stack.getQuantity();
		}
		return total;
	}
}
