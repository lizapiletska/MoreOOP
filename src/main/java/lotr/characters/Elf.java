package lotr.characters;

import lotr.Character;
import lotr.kicks.ElfKickStrategy;

/**
 * Elf character implementation.
 * Attributes: power=10, hp=10
 * Method: kick() uses the ElfKickStrategy (kill weaker, or decrease power by 1)
 */
public class Elf extends Character {
    private static final int INITIAL_POWER = 10;
    private static final int INITIAL_HP = 10;

    public Elf() {
        super(INITIAL_HP, INITIAL_POWER, new ElfKickStrategy());
    }
}