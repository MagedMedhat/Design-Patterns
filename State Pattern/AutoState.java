public class AutoState implements WeaponState {
    private Weapon w;
    private boolean holding=false;

    public AutoState(Weapon w){
        this.w=w;
    }

    @Override
    public void pressTrigger(){
        holding=true;
        System.out.println("[Auto] Holding trigger...");
        while (holding && w.getAmmo()>0) {
            w.fireOneBullet();
        }

        if(w.getAmmo()==0){
            w.setState(w.getReloading());
            w.reload();
        }

    }

    @Override
    public void releaseTrigger(){
        holding=false;
        System.out.println("[Auto] Trigger released");
    }

    @Override
    public void reload(){
        w.setState(w.getReloading());
        w.reload();
    }
}
