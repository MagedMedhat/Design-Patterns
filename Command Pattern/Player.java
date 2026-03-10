public class Player {
    private String name;

    public Player(String name){
        this.name=name;
    }

    public void jump(){
        System.out.println(name+" jumps high!");
    }

    public void attack(){
        System.out.println(name+" attacks the enemy!");
    }

    public void dodge(){
        System.out.println(name+" dodges quickly!");
    }

    

    
}
