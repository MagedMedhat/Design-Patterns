public class Pistol extends Weapon {
    WeaponSkinFactory skinFactory;

    public Pistol(WeaponSkinFactory skinFactory){
        this.skinFactory=skinFactory;
    }

    void prepare(){
        System.out.println("Preparing pistol with specialized skins...");
        barrelSkin=skinFactory.createBarrelSkin();
        gripSkin=skinFactory.createGripSkin();
        setName("Phantom Viper - Pistol");
    }
}
