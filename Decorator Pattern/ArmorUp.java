public class ArmorUp extends EnemyBuff {
    public ArmorUp(Enemy enemy){
        super(enemy);
    }

    @Override
    public int getAttack(){
        return enemy.getAttack();
    }

    @Override
    public int getDefense(){
        return enemy.getDefense()+5;
    }

    @Override
    public String getDescription(){
        return enemy.getDescription()+", with ArmorUp";
    }
}
