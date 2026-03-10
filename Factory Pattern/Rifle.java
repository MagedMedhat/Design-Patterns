public class Rifle extends Weapon {
    WeaponSkinFactory skinFactory;

    public Rifle(WeaponSkinFactory skinFactory){
        this.skinFactory=skinFactory;
    }

    void prepare(){
        System.out.println("Equipping rifle with tactical skins...");
        barrelSkin=skinFactory.createBarrelSkin();
        gripSkin=skinFactory.createGripSkin();
        setName("Shadow Reaper - Rifle");
    }
}
