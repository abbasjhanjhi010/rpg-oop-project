import java.lang.Math;
import java.util.Random;
import java.util.ArrayList;

public abstract class Combatant {
	//Attributes
	private static int difficulty;
	private String name;
	private int maxHP, maxMP, HP, MP, damage;
	private ArrayList<Skill> skills = new ArrayList<Skill>();
	private static final Random rng = new Random();
	
	//Constructor
	protected Combatant(String name, int maxHP, int maxMP, int damage) {
		setName(name);
		this.maxHP = maxHP;
		this.HP = maxHP;
		this.maxMP = maxMP;
		this.MP = maxMP;
		this.damage = damage;
	}
	
	//Getter/Setter
	public static int getDifficulty() {
		return difficulty;
	}

	public static void setDifficulty(int difficulty) {
		Combatant.difficulty = difficulty;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		if (name == null || name.isBlank()) {
			throw new IllegalArgumentException("Name cannot be blank.");
		}
		this.name = name;
	}

	public int getMaxHP() {
		return maxHP;
	}

	public void setMaxHP(int maxHP) {
		this.maxHP = maxHP;
	}

	public int getMaxMP() {
		return maxMP;
	}

	public void setMaxMP(int maxMP) {
		this.maxMP = maxMP;
	}

	public int getHP() {
		return HP;
	}

	public void setHP(int hP) {
		HP = hP;
	}

	public int getMP() {
		return MP;
	}

	public void setMP(int mP) {
		MP = mP;
	}

	public int getDamage() {
		return damage;
	}

	public void setDamage(int damage) {
		this.damage = damage;
	}

	public ArrayList<Skill> getSkills() {
		return skills;
	}

	public void setSkills(ArrayList<Skill> skills) {
		this.skills = skills;
	}

	//toString
	@Override
	public String toString() {
		return getClass().getSimpleName() + " [name= " + name + ", maxHP = " + maxHP + ", maxMP = "  + maxMP + "]";
	}

	//Other methods
	public void addSkill(Skill s) {
		skills.add(s);
	}	
	
	// abbas start
	// Applies the usual random variation (0.8x - 1.5x) to a base damage value.
	protected int rollDamage(int baseDamage) {
		return (int) Math.round(baseDamage * rng.nextDouble(0.8, Math.nextUp(1.5)));
	}

	public void attack(Combatant target) {
		System.out.printf("\n%s attacked!", getName());
		target.takeDMG(rollDamage(getDamage()));
	}
	// abbas end
	
	public double skillMulti() {
		return 1.0;
	}
	
	public double defMulti() {
		return 1.0;
	}
	
	public void takeDMG(int damage) {
		damage = (int) Math.round(damage * defMulti());
		HP = Math.max(0, HP - damage);
		System.out.printf("\n%s took %d damage!", getName(), damage);
	}
	
	public void healHP(int amount) {
		int cap = (int) (getMaxHP() * 1.2);
		int healed = Math.min(amount, cap - getHP());
		if (healed <= 0) {
			System.out.printf("\n%s reached maxed HP overheal.", getName());
		}
		else {
			setHP(getHP() + healed);
			System.out.printf("\n%s healed for %d HP", getName(), healed);
		}
	}
	
	public void healMP(int amount) {
		int cap = (int) (getMaxMP() * 1.2);
		int healed = Math.min(amount,  cap - getMP());
		if (healed <= 0) {
			System.out.printf("\n%s reached maxed MP overheal.", getName());
		}
		else {
			setMP(getMP() + healed);
			System.out.printf("\n%s regenerated %d MP", getName(), healed);
		}
	}
	
	public boolean isAlive() {
		return getHP() > 0;
	}
	

}