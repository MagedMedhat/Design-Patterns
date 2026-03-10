public class PoisonEffect extends EnemyBuff {
    public PoisonEffect(Enemy enemy){
        super(enemy);
    }

    @Override
    public int getAttack(){
        return enemy.getAttack()+3;
    }

    @Override
    public int getDefense(){
        return enemy.getDefense();
    }

    @Override
    public String getDescription() {
        return enemy.getDescription()+", with PoisonEffect";
    }
}
