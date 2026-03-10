public class BurstState implements WeaponState {
    private Weapon w;
    private final int Burst=3;

    public BurstState(Weapon w){
        this.w=w;
    }

    @Override public void pressTrigger(){
        System.out.println("[Burst] Firing "+Burst+" shots...");
        for(int i=0;i<Burst;i++){
            if(!w.fireOneBullet()){
                w.setState(w.getReloading());
                w.reload();
                return;
            }
        }
    }

    @Override public void releaseTrigger(){}

    @Override
    public void reload(){
        w.setState(w.getReloading());
        w.reload();
    }
}
