public class DodgeCommand implements Command {
    Player player;

    public DodgeCommand(Player player){
        this.player=player;
    }

    public void execute(){
        player.dodge();
    }
}
