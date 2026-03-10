public class Main {
    public static void main(String[] args) {
        GameController controller=new GameController();

        Player hero = new Player("Knight");

        Command jump=new JumpCommand(hero);
        Command attack=new AttackCommand(hero);
        Command dodge=new DodgeCommand(hero);

        controller.setCommand(0, jump);
        controller.setCommand(1, attack);
        controller.setCommand(2, dodge);

        controller.pressButton(0);
        controller.pressButton(1);
        controller.pressButton(2);
        controller.pressButton(3);

        

    }
}
