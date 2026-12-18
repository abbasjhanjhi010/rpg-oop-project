import java.util.Random;

public abstract class Skill {
	//attributes
	private String name;
	private int cost, power;
	private static final Random rng = new Random();
	
	//constructor
	public Skill(String name, int cost, int power) {
		this.name = name;
		this.cost = cost;
		this.power = power;
	}

	//getter / setter
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getCost() {
		return cost;
	}

	public void setCost(int cost) {
		this.cost = cost;
	}

	public int getPower() {
		return power;
	}

	public void setPower(int power) {
		this.power = power;
	}
	
	//toString
	@Override
	public String toString() {
		return "Skill [name=" + name + ", cost=" + cost + ", damage=" + power + "]";
	}

	//other methods
	public boolean isOffensive() {
		return true;
	}
	
	protected int roll(Combatant user) {
		return (int) Math.round((power * user.skillMulti() * rng.nextDouble(0.8, Math.nextUp(1.5))));
	}
	
	public void use(Combatant user, Combatant target) {
		user.setMP(user.getMP() - cost);
		System.out.printf("\n%s cast %s!", user.getName(), getName());
		skillEffect(user, target);
	}
	
	protected abstract void skillEffect(Combatant user, Combatant target);
	
	public boolean canCast(Combatant user) {
		if (getCost() > user.getMP()) {
			return false;
		}
		else {
			return true;
		}
	}
}
