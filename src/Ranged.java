// abbas start
// A weapon used from a distance (bow, crossbow). It behaves exactly like any other
// Weapons object, except that the game treats it as "ranged": the player fires it with
// the Shoot action, and the Goblin King can only be hurt by it during his second phase.
public class Ranged extends Weapon {
	
	//Constructor
    public Ranged(String weaponName, int weaponPower, int weaponPrice) {
        super(weaponName, weaponPower, weaponPrice);
    }
    
    //Other methods
    @Override
    public boolean isRanged() {
        return true;
    }

}
// abbas end
