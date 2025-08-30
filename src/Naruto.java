// Naruto class with RASENGAN ATTACK

public class Naruto extends Ninja{

    private String jutsu;

    Naruto(){
        super("Naruto Uzumaki!");
        this.jutsu = "RASENGAN";
    }

    public void attack(){
        System.out.println(name + " uses " + jutsu + "!  \uD83C\uDF00");
    }

    public void defense(){
        System.out.println(name + " uses Shadow Clone to Dodge");
    }

    public void sayCatchPhrase(){
        System.out.println(name + ": Believe it  \uD83D\uDD25");
    }

    public void sayCatchPhrase(String target){
        System.out.println(name + ": Believe it, "+target+" \uD83D\uDD25!");
    }
}