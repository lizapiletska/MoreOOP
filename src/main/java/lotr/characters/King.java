package lotr.characters;

import lotr.Character;
import lotr.kicks.CriticalKickStrategy;

import java.util.concurrent.ThreadLocalRandom;

/**
 * King character implementation.
 * Attributes: power=from 5 to 15, hp=from 5 to 15
 * Method: kick() uses CriticalKickStrategy (damage = random number up to power)
 */
public class King extends Character {
    private static final int MIN_STAT = 5;
    private static final int MAX_STAT = 15;

    public King() {
        // Stats are randomly generated within the specified range [min, max] inclusive.
        super(
                ThreadLocalRandom.current().nextInt(MIN_STAT, MAX_STAT + 1), // HP
                ThreadLocalRandom.current().nextInt(MIN_STAT, MAX_STAT + 1), // Power
                new CriticalKickStrategy() // Shared strategy with Knight to remove duplication
        );
    }
}