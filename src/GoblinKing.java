// abbas start
// Final boss. The fight is split in two halves, based on his remaining HP:
//   Phase 1 (above 50% HP): he keeps his distance. Shooting works; rushing him in melee hurts you.
//   Phase 2 (50% HP or below): he charges you. He is too close to shoot, so only melee works.
public class GoblinKing extends Enemy {

	// Damage you take each time you melee him in phase 1.
	private static final int wrathDamage = 8;

	// How many times the player has rushed him in melee during phase 1 (used for the hint).
	private int wrathHits = 0;

	public GoblinKing() {
		super("Goblin King", 150, 75, 10, 100);
		addSkill(new Fireball());
		addSkill(new Heal());
	}

	public boolean rangedPhase() {
		return getHP() * 2 > getMaxHP();
	}
	@Override
	public String getPhaseHint() {
		if (rangedPhase()) {
			return "PHASE 1: The King keeps his distance. SHOOT him (5) - rushing in will hurt!";
		}
		return "PHASE 2: The King is on top of you. Too close to shoot - strike him with Attack (1).";
	}

	// Called by checkMeleeAtk when the player attacks in melee during phase 1.
	public void closeCombatWrath(Player player) {
		System.out.printf("\nYou rush the Goblin King and he lashes out as you close in!");
		player.takeDMG(wrathDamage);
		wrathHits++;
		// Hint shown once, after the 2nd melee hit. Eclipse cannot show italics, so "range" is wrapped in double asterisks.
		if (wrathHits == 2) {
			System.out.print("\n\nsshh.... it might be wiser staying at **range** from a scary boss");
		}
	}

	// Same as a normal hit, plus an announcement when he crosses the 50% line.
	@Override
	public void takeDMG(int damage) {
		boolean wasRangedPhase = rangedPhase();
		super.takeDMG(damage);
		if (wasRangedPhase && !rangedPhase() && isAlive()) {
			System.out.print("\n\n*** The Goblin King roars and charges straight at you! ***"
					+ "\nHe is too close to shoot now. Strike him with Attack (1)!");
		}
	}
// abbas end

	//overrides Goblin King specific methods
	@Override
	public boolean isBossFight() {
		return true;
	}

	@Override
	public String spawnIntro() {
		return "\n\n*** The Goblin King blocks your path! ***"
				+ "\nPhase 1: he keeps his distance. Closing in hurts - use a ranged weapon (5. Shoot)."
				+ "\nPhase 2: at half health he charges you. He is too close to shoot - fight with Attack."
				+ "\nThere is no escape, and magic can't hurt him. Visit the shop (4) if you need gear.";
	}

	@Override
	public String escapeBlockedMessage() {
		return "\nThere is no escape from the Goblin King!";
	}

	@Override
	public String skillBlockedMessage(Skill skill) {
		if (skill.isOffensive()) {
			return "\nThe Goblin King's aura snuffs out your spell! Use your weapons.";
		}
		return null;
	}

	@Override
	public String shootBlockedMessage() {
		if (rangedPhase()) {
			return null;
		}
		return "\nThe Goblin King is too close to shoot! Fight him with Attack.";
	}

	@Override
	public void checkMeleeAtk(Player player) {
		if (rangedPhase()) {
			closeCombatWrath(player);
		}
	}

	@Override
	public void takeTurn(Player target) {
		java.util.ArrayList<Skill> skills = getSkills();
		if (!skills.isEmpty() && new java.util.Random().nextInt(10) >= 8) {
			Skill s = skills.get(new java.util.Random().nextInt(skills.size()));
			if (s.canCast(this)) {
				s.use(this, target);
			} else {
				System.out.printf("\n%s tried to cast %s but failed!", getName(), s.getName());
			}
		} else {
			attack(target);
		}
	}
	
	@Override
	protected double fleeThreshold() {
		return 0;
	}	
}


