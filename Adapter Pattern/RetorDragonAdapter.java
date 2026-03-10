public class RetorDragonAdapter implements ModernMonster {
    private RetroDragon retroDragon;

    public RetorDragonAdapter(RetroDragon retroDragon){
        this.retroDragon=retroDragon;
    }

    @Override
    public void attack(){
        System.out.println("The Adapter Translating attack to modern game system...");
        retroDragon.breath_fire();
    }

    @Override
    public void move(){
        System.out.println("The Adapter Translating movement to modern game system...");
        retroDragon.fly();
    }
}
