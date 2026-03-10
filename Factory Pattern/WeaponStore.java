public abstract class WeaponStore {
    public Weapon orderWeapon(String type){
        Weapon weapon;

        weapon=createWeapon(type.toLowerCase());
        weapon.prepare();
        weapon.display();
        return weapon;
    }

    protected abstract Weapon createWeapon(String type);
}
