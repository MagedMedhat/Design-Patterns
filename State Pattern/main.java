public class main {
    public static void main(String[] args) {
        Weapon weapon=new Weapon(5, 12);

        weapon.selectSingle();
        weapon.pressTrigger();
        weapon.pressTrigger();
        weapon.reload();

        sleep(2500);// wait a bit so reload finishes before continuing

        weapon.selectBurst();
        weapon.pressTrigger();
        weapon.pressTrigger();

        sleep(2500);

        weapon.selectAuto();
        weapon.pressTrigger();
        weapon.releaseTrigger();
       
        sleep(2500);

        System.out.println("\n[TEST] Shooting during reload:");
        weapon.reload();
        weapon.pressTrigger();

        sleep(2500);

        weapon.reload();
        sleep(2500);

    }
    private static void sleep(long ms){
        try{
            Thread.sleep(ms);
        }
        catch(InterruptedException e){
            e.printStackTrace();
        }
    }
}
