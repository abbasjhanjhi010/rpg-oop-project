public class Weapons {
    private String weaponName;
    private int weaponPower;
    private int weaponPrice;

    public Weapons(String weaponName, int weaponPower, int weaponPrice) {
        this.weaponName = weaponName;
        this.weaponPower = weaponPower;
        this.weaponPrice = weaponPrice;
    }

    public String getWeaponName() {
        return weaponName;
    }

    public void setWeaponName(String weaponName) {
        this.weaponName = weaponName;
    }

    public int getWeaponPower() {
        return weaponPower;
    }

    public void setWeaponPower(int weaponPower) {
        this.weaponPower = weaponPower;
    }

    public int getWeaponPrice() {
        return weaponPrice;
    }

    public void setWeaponPrice(int weaponPrice) {
        this.weaponPrice = weaponPrice;
    }

}
