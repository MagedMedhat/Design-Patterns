public class JungleWeaponStore extends WeaponStore {
    protected Weapon createWeapon(String type){
        Weapon weapon=null;
        WeaponSkinFactory skinFactory=new JungleWeaponSkinFactory();

        if(type.equals("pistol")){
            weapon=new Pistol(skinFactory);
        }
        else if(type.equals("rifle")){
            weapon=new Rifle(skinFactory);
        }
        return weapon;
    }
}
