public abstract class Player extends Combatant {

	private int difficulty = 1;
	private final Inventory inventory = new Inventory();
	// abbas start
	private Weapons meleeWeapon;   // used by Attack
	private Weapons rangedWeapon;  // used by Shoot
	// abbas end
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

	// abbas start
	public Weapons getMelee() {
		return meleeWeapon;
	}

	public Weapons getRanged() {
		return rangedWeapon;
	}

	public boolean hasRangedWeapon() {
		return rangedWeapon != null;
	}

	// The shop still calls setWeapon(); the weapon goes into the slot that matches its type,
	// so buying a crossbow no longer replaces your sword.
	public void setWeapon(Weapons weapon) {
		if (weapon.isRanged()) {
			this.rangedWeapon = weapon;
		} else {
			this.meleeWeapon = weapon;
		}
	}
	// abbas end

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

	// abbas start
	// Melee damage: base damage + melee weapon (bare fists if none). Used by attack().
	@Override
	public int getDamage() {
		int weaponBonus = 0;
		if (meleeWeapon != null) {
			weaponBonus = meleeWeapon.getWeaponPower();
		}
		return super.getDamage() + weaponBonus;
	}
	// abbas end

	// abbas start
	// Ranged attack: base damage + ranged weapon. Callers must check hasRangedWeapon() first.
	public void shoot(Combatant target) {
		System.out.printf("\n%s fired the %s!", getName(), rangedWeapon.getWeaponName());
		// super.getDamage() is the unmodified base damage (no melee weapon bonus)
		target.takeDMG(rollDamage(super.getDamage() + rangedWeapon.getWeaponPower()));
	}
	// abbas end

}
