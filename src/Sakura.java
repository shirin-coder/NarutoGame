// Sakura class with Healing ability
public class Sakura extends Ninja {
    private String jutsu;

    public Sakura() {
        super("Sakura Haruno");
        this.jutsu = "Medical Ninjutsu";
    }

    @Override
    public void attack() {
        System.out.println(name + " attacks with a punch! 👊");
    }

    @Override
    public void defense() {
        System.out.println(name + " defends using chakra-enhanced strength! 💪");
    }

    // Healing method
    public void heal(Ninja ally) {
        int healAmount = 20;
        if (ally.health + healAmount > MAX_HEALTH) {
            ally.health = MAX_HEALTH;
        } else {
            ally.health += healAmount;
        }
        System.out.println(name + " heals " + ally.name + " by " + healAmount + " HP! ❤️");
    }
}