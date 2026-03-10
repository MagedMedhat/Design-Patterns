public abstract class Weapon{
    String name;
    String barrelSkin;
    String gripSkin;

    abstract void prepare();

    public void display(){
        System.out.println("=== Weapon Loadout ===");
        System.out.println("Weapon: " + name);
        System.out.println("Barrel Skin: " + barrelSkin);
        System.out.println("Grip Skin: " + gripSkin);
        System.out.println("Ready for deployment.\n");
    }

    public void setName(String name){
        this.name=name;
    }

    public String getName(){
        return name;
    }

}