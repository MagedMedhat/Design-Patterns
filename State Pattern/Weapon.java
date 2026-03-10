public class Weapon {
    private WeaponState singleShot;
    private WeaponState burst;
    private WeaponState auto;
    private WeaponState reloading;

    private WeaponState state;
    private WeaponState selectedMode;

    private int magSize;
    private int ammoInMag;
    private int reserveAmmo;

    public Weapon(int magSize,int reserveAmmo){
        this.magSize=magSize;
        this.ammoInMag=magSize;
        this.reserveAmmo=reserveAmmo;

        singleShot = new SingleShotState(this);
        burst = new BurstState(this);
        auto = new AutoState(this);
        reloading = new ReloadingState(this);

        selectedMode=singleShot;
        state=singleShot;
    }

    public void pressTrigger(){
        state.pressTrigger();
    }

    public void releaseTrigger(){
        state.releaseTrigger();
    }

    public void reload(){
        state.reload();
    }

    public boolean fireOneBullet(){
        if(ammoInMag>0){
            ammoInMag--;
            System.out.println("Bang! ammo="+ ammoInMag+"/"+magSize+" reserve="+reserveAmmo);
            return true;
        }
        else{
            System.out.println("*Click* (empty) reserve="+reserveAmmo);
            return false;
        }
    }

    public void performReload(){
        int need =magSize-ammoInMag;
        int take=Math.min(need, reserveAmmo);
        ammoInMag+=take;
        reserveAmmo-=take;
        System.out.println("Reloaded. ammo="+ammoInMag+"/"+magSize+" reserve="+reserveAmmo);
    }

    public void setState(WeaponState s){
        state=s;
    }

    public WeaponState getSingleShot(){
        return singleShot;
    }

    public WeaponState getBurst(){
        return burst;
    }

    public WeaponState getAuto(){
        return auto;
    }

    public WeaponState getReloading(){
        return reloading;
    }

    public void selectSingle(){
        selectedMode=singleShot;
        state=singleShot;
        System.out.println("[MODE] Single");
    }

    public void selectBurst(){
        selectedMode=burst;
        state=burst;
        System.out.println("[MODE] Burst");
    }

    public void selectAuto(){
        selectedMode=auto;
        state=auto;
        System.out.println("[MODE] Auto");
    }

    public void backToSelectedMode(){
        state=selectedMode;
    }

    public int getAmmo(){
        return ammoInMag;
    }

}
