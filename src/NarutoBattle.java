import java.util.Random;

// Battle Engine
public class NarutoBattle {
    public static void main(String[] args) {
        System.out.println("🍥 Naruto Battle Simulator 🍥\n");

        Naruto naruto = new Naruto();
        Sasuke sasuke = new Sasuke();
        Sakura sakura = new Sakura();

        // Show catchphrases
        naruto.sayCatchPhrase();
        naruto.sayCatchPhrase("Sasuke");
        sasuke.sayCatchPhrase();

        System.out.println("\n⚔️ Let the battle begin! ⚔️\n");

        Random rand = new Random();

        while (naruto.isAlive() && sasuke.isAlive()) {
            // Naruto attacks Sasuke
            naruto.attack();
            int narutoHit = rand.nextInt(25) + 5;
            sasuke.health -= narutoHit;
            sasuke.defense();
            sasuke.showStats();

            if (!sasuke.isAlive()) {
                break;
            }

            // Sasuke attacks Naruto
            sasuke.attack();
            int sasukeHit = rand.nextInt(25) + 5;
            naruto.health -= sasukeHit;
            naruto.defense();
            naruto.showStats();

            // Sakura heals Naruto randomly
            if (rand.nextBoolean()) {
                sakura.heal(naruto);
                naruto.showStats();
            }

            System.out.println("\n---------------------\n");
        }

        System.out.println("\n🏆 Battle Result:");
        if (naruto.isAlive()) {
            System.out.println("🍥 Naruto wins and saves the day! 🍥");
        } else {
            System.out.println("⚡ Sasuke wins... The rivalry continues! ⚡");
        }
    }
}