public class AttackCommand implements Command {
    Player player;

    public AttackCommand(Player player){
        this.player=player;
    }

    public void execute(){
        player.attack();
    }
}
