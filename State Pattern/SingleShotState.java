public class SingleShotState implements WeaponState {
    private Weapon w;
    public SingleShotState(Weapon w){
        this.w=w;
    }

    @Override
    public void pressTrigger(){
        System.out.println("[Single] Firing once...");
        if(!w.fireOneBullet()){
            w.setState(w.getReloading());
            w.reload();
        }
    }

    @Override
    public void releaseTrigger(){}

    @Override
    public void reload(){
       w.setState(w.getReloading());
       w.reload();
    }
}
