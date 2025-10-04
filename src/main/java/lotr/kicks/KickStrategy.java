package lotr.kicks;

import lotr.Character;

/**
 * Strategy Pattern: Interface for all kick behaviors.
 * This separates the character's core attributes from its fighting logic,
 * allowing for easier addition of new character types or kick styles in the future.
 */
public interface KickStrategy {
    /**
     * Defines the specific combat behavior (kick) for the character.
     *
     * @param kicker The character performing the kick (the attacker).
     * @param opponent The character receiving the kick (the defender).
     */
    void kick(Character kicker, Character opponent);
}