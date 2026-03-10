public class gameCharacter {
    private MoveBehavior moveBehavior;
    private AttackBehavior attackBehavior;

    public gameCharacter(MoveBehavior mb, AttackBehavior ab){
        this.moveBehavior=mb;
        this.attackBehavior=ab;
    }

    public void performMove(){
        moveBehavior.move();
    }

    public void performAttack(){
        attackBehavior.attack();
    }

    public void setMoveBehavior(MoveBehavior mb){
        this.moveBehavior=mb;
    }

    public void setAttackBehavior(AttackBehavior ab){
        this.attackBehavior=ab;
    }

    public void display(){
        System.out.println("I am a powerful game character!");
    }
}
