public class RageMode extends EnemyBuff {
    public RageMode(Enemy enemy){
        super(enemy);
    }

    @Override
    public int getAttack(){
        return enemy.getAttack()+7;
    }

    @Override
    public int getDefense(){
        return enemy.getDefense()+3;
    }

    @Override
    public String getDescription() {
        return enemy.getDescription()+", in RageMode";

    }
}
