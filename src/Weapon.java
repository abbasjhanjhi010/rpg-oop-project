
public class Weapon extends Item{
	//Attributes
	private final int POWER;
	
	//Constructor
	public Weapon(String name, int power, int price) {
		super(name, "+" + power + " damage", price);
		this.POWER = power;
	}
	
	//Getter
	public int getPower() {
		return POWER;
	}

	//Other methods
	public boolean isRanged() {
		return false;
	}
	
	@Override
	public void use(Player user) {
		user.setWeapon(this);
		System.out.printf("\n%s equipped %s", user.getName(), getName());
	}
}
