import java.util.Random;

public abstract class Player extends Combatant {
	private final Inventory inventory = new Inventory();
	private Weapon meleeWeapon;
	private Weapon rangedWeapon;
	private int gold = 10;
	private static final Random rng = new Random();
	protected Player(String name, int maxHP, int maxMP, int damage) {
		super(name, maxHP, maxMP, damage);
	}
	
	public Inventory getInventory() {
		return inventory;
	}
	
	public Weapon getMelee() {
		return meleeWeapon;
	}
	
	public Weapon getRanged() {
		return rangedWeapon;
	}
	
	public boolean hasRangedWeapon() {
		return rangedWeapon != null;
	}

	public void setWeapon(Weapon weapon) {
		if (weapon.isRanged()) {
			this.rangedWeapon = weapon;
		}
		else {
			this.meleeWeapon = weapon;
		}
	}
	
	public int getGold() {
		return gold;
	}
	
	public void setGold(int amount) {
		gold = amount;
	}
	
	public void victoryRegen() {
		healHP(rng.nextInt(1,11));
		healMP(rng.nextInt(1,6));
		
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
		super.takeDMG(dmg * getDifficulty());
	}
	
	@Override
	public int getDamage() {
		int weaponBonus = 0;
		if (meleeWeapon != null) {
			weaponBonus = meleeWeapon.getPower();
		}
		return super.getDamage() + weaponBonus;
	}
	
	public void shoot(Combatant target) {
		System.out.printf("\n%s fired the %s!", getName(), rangedWeapon.getName());
		target.takeDMG(rollDamage(super.getDamage() + rangedWeapon.getPower()));
	}
	
	public void addGold(int amount) {
		gold += amount;
	}
	
	public boolean spendGold(int amount) {
		if (amount > gold) {
			return false;
		}
		else {
			gold -= amount;
			return true;
		}
	}
}