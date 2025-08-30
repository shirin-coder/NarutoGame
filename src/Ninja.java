public abstract class Ninja implements Fighter{
    protected String name;
    protected int health;
    static final int MAX_HEALTH = 100;

    Ninja(String name){
        this.name = name;
        this.health = MAX_HEALTH;
    }

    public void showStats(){
        System.out.println(name + " has " + health + " HP Left!!");
    }

    public boolean isAlive(){
        return health > 0;
    }

}