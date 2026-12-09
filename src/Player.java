
public abstract class Player extends Combatant {
	
	private int difficulty = 1;
	private final Inventory inventory = new Inventory();
	protected Player(String name, int maxHP, int maxMP, int damage) {
		super(name, maxHP, maxMP, damage);
	}
	
	public int getDifficulty() {
		return difficulty;
	}
	
	public void setDifficulty(int diff) {
		this.difficulty = diff;
	}
	
	public Inventory getInventory() {
		return inventory;
	}
	
	public void pickUp(Item item) {
		if (item == null) {
			return;
		}
		if (inventory.add(item)) {
			System.out.printf("\n%s picked up a %s", getName(), item.getName());
		}else {
			System.out.printf("\nInventory full. %s was left behind.", item.getName(),getName());
		}
	}
	
	@Override
	public void takeDMG(int dmg) {
		super.takeDMG(dmg * difficulty);
	}
}