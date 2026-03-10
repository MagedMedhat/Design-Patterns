import java.util.Timer;
import java.util.TimerTask;

public class ReloadingState implements WeaponState {
    private Weapon w;
    public ReloadingState(Weapon w){
        this.w=w;
    }

    @Override
    public void pressTrigger(){
        System.out.println("[Reloading] Can't fire while reloading!");
    }

    @Override
    public void releaseTrigger(){}

    @Override
    public void reload(){
        System.out.println("[Reloading] ... (2s)");
        new Timer().schedule(new TimerTask() {
            @Override
            public void run(){
                w.performReload();
                w.backToSelectedMode();
            }
        }, 2000);
    }
}
