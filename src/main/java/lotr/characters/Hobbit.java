package lotr.characters;

import lotr.Character;
import lotr.kicks.CryKickStrategy;

/**
 * Hobbit character implementation.
 * Attributes: power=0, hp=3
 * Method: kick() uses the CryKickStrategy (toCry)
 */
public class Hobbit extends Character {
    private static final int INITIAL_POWER = 0;
    private static final int INITIAL_HP = 3;

    public Hobbit() {
        super(INITIAL_HP, INITIAL_POWER, new CryKickStrategy());
    }
}