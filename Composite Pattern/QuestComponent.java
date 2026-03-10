public abstract class QuestComponent {
    protected String name;

    public QuestComponent(String name){
        this.name=name;
    }

    public void add(QuestComponent qc){
        throw new UnsupportedOperationException();
    }

    public void remove(QuestComponent qc){
        throw new UnsupportedOperationException();
    }

    public QuestComponent getChild(int i){
        throw new UnsupportedOperationException();
    }

    public String getName(){
        return name;
    }

    public void markComplete(){
        throw new UnsupportedOperationException();
    }

    public boolean isCompleted(){
        throw new UnsupportedOperationException();
    }

    public void showProgress(String indent){
        throw new UnsupportedOperationException();
    }

    public void giveReward(){
        throw new UnsupportedOperationException();
    }
}
