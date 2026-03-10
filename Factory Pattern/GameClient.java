public class GameClient {
    public static void main(String[] args) {
        WeaponStore urbanStore=new UrbanWeponStore();
        WeaponStore jungleStore=new JungleWeaponStore();

        System.out.println(">> Urban Loadout:");
        Weapon w1=urbanStore.orderWeapon("rifle");

        System.out.println(">> Jungle Loadout:");
        Weapon w2=jungleStore.orderWeapon("pistol");
    }
}
