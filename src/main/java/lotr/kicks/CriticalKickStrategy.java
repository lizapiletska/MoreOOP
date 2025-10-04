package lotr.kicks;

import lotr.Character;

import java.util.concurrent.ThreadLocalRandom;

/**
 * Refactor code to remove code duplication in King and Knight.
 * This strategy handles the logic for King and Knight, where damage is a random
 * number up to the attacker's current power.
 */
public class CriticalKickStrategy implements KickStrategy {
    /**
     * Implements the King/Knight kick logic:
     * - Decrease HP of the enemy by a random number which will be in the range of his power (1 to power).
     */
    @Override
    public void kick(Character kicker, Character opponent) {
        int damage = 0;
        int kickerPower = kicker.getPower();

        // Damage is a random number which will be in the range [1, kickerPower]
        if (kickerPower > 0) {
            damage = ThreadLocalRandom.current().nextInt(kickerPower) + 1;
        }

        opponent.setHp(opponent.getHp() - damage);

        if (damage > 0) {
            System.out.println("Critical Hit! " + kicker.getClass().getSimpleName() + " dealt " + damage
                    + " damage. " + opponent.getClass().getSimpleName() + " now has " + opponent.getHp() + " HP.");
        } else {
            System.out.println("No damage " + kicker.getClass().getSimpleName() + " tried to kick, but it did no damage (Power: " + kickerPower + ").");
        }
    }
}