public class Sasuke extends Ninja{
    private String jutsu;

    Sasuke(){
        super("Sasuke Uchiha");
        this.jutsu = "Chidori";
    }

    public void attack(){
        System.out.println(name + " Strikes with " + jutsu + "! ⚡");
    }

    public void defense(){
        System.out.println(name + " uses Susano Defense ! ⚡");
    }

    public void sayCatchPhrase(){
        System.out.println(name + ": I am going to restore my Clan's honor ⚔\uFE0F");
    }
}