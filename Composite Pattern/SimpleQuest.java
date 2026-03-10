public class SimpleQuest extends QuestComponent {
    private boolean completed=false;
    private final int xpReward;

    public SimpleQuest(String name,int xpReward){
        super(name);
        this.xpReward=xpReward;
    }

    @Override
    public void markComplete(){
        if(!completed){
            completed=true;
            System.out.println("Quest completed: "+name+" (+"+xpReward+"XP)");
        giveReward();
        }
    }

    @Override
    public boolean isCompleted(){
        return completed;
    }

    @Override
    public void showProgress(String indent){
        String status=isCompleted()?"[✓]" : "[ ]";
        System.out.println(indent+status+" "+name);
    }

    @Override
    public void giveReward(){
        System.out.println("  Reward: Granted " +xpReward+" XP for '"+name+"'.");
    }
}
