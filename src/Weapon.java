
public class Weapon extends Item{
	private final int POWER;
	
	public Weapon(String name, int power, int price) {
		super(name, "+" + power + " damage", price);
		this.POWER = power;
	}
	
	public int getPower() {
		return POWER;
	}
	
	public boolean isRanged() {
		return false;
	}
	
	@Override
	public void use(Player user) {
		user.setWeapon(this);
		System.out.printf("\n%s equipped %s", user.getName(), getName());
	}
}
