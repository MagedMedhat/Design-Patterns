public class HealthBarView implements HealthObserver{
    @Override
    public void updateHealth(int health,int maxHealth){
        int barLenght=20;
        int filled=(int) ((health/(double)maxHealth)*barLenght);

        StringBuilder bar=new StringBuilder("[");
        for(int i=0;i<barLenght;i++){
            if(i<filled){
                bar.append("|");
            }
            else{
                bar.append(" ");
            }
        }
        bar.append("] ").append(health).append("/").append(maxHealth);
        System.out.println("[HEALTH BAR] "+bar);
    }
}
