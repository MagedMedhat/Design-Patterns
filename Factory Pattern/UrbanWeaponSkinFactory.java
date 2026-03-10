public class UrbanWeaponSkinFactory implements WeaponSkinFactory {
    @Override
    public String createBarrelSkin(){
        return "Concrete Strike";
    }

    @Override
    public String createGripSkin(){
        return "Steel Pulse Grip";
    }
}
