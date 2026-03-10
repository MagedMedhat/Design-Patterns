public class PowerUp extends EnemyBuff {
    public PowerUp(Enemy enemy){
        super(enemy);
    }

    @Override
    public int getAttack(){
        return enemy.getAttack()+5;
    }

    @Override
    public int getDefense(){
        return enemy.getDefense();
    }

    @Override
    public String getDescription(){
        return enemy.getDescription()+", with PowerUp";
    }
}
