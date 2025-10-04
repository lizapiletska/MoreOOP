package lotr.characters;

import lotr.Character;
import lotr.kicks.CriticalKickStrategy;

import java.util.concurrent.ThreadLocalRandom;

/**
 * Knight character implementation.
 * Attributes: power=from 2 to 12, hp=from 2 to 12
 * Method: kick() uses CriticalKickStrategy (like King)
 */
public class Knight extends Character {
    private static final int MIN_STAT = 2;
    private static final int MAX_STAT = 12;

    public Knight() {
        // Stats are randomly generated within the specified range [min, max] inclusive.
        super(
                ThreadLocalRandom.current().nextInt(MIN_STAT, MAX_STAT + 1), // HP
                ThreadLocalRandom.current().nextInt(MIN_STAT, MAX_STAT + 1), // Power
                new CriticalKickStrategy() // Shared strategy with King to remove duplication
        );
    }
}