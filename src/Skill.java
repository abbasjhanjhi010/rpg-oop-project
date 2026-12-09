import java.util.Random;

public abstract class Skill {
	//attributes
	private String name;
	private int cost, power;
	private boolean heal;
	private static final Random rng = new Random();
	
	//constructor
	public Skill(String name, int cost, int power, boolean heal) {
		this.name = name;
		this.cost = cost;
		this.power = power;
		this.heal = heal;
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

	public boolean getHeal() {
		return heal;
	}
	
	public void setHeal(boolean heal) {
		this.heal = heal;
	}
	
	//toString
	@Override
	public String toString() {
		return "Skill [name=" + name + ", cost=" + cost + ", damage=" + power + "]";
	}

	//other methods
	public void use(Combatant user, Combatant target) {
		user.setMP(user.getMP() - cost);
		System.out.printf("\n%s cast %s!", user.getName(), getName());			
		if (!heal) {
			target.takeDMG((int) Math.round((power * rng.nextDouble(0.8, Math.nextUp(1.5)))));
		}
		else {
			user.healHP(power);
		}
	}
	
	public boolean canCast(Combatant user) {
		if (getCost() > user.getMP()) {
			return false;
		}
		else {
			return true;
		}
	}
}
