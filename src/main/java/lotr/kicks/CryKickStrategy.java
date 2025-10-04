package lotr.kicks;

import lotr.Character;

import java.util.concurrent.ThreadLocalRandom;

public class CryKickStrategy implements KickStrategy {
    /**
     * Implements the Hobbit's kick logic: toCry().
     * A Hobbit's power is 0, so this kick does no damage (hp remains unchanged).
     */
    @Override
    public void kick(Character kicker, Character opponent) {
        // The Hobbit's kick method should call toCry()
        toCry();
        // No damage is applied to the opponent.
    }

    private void toCry() {
        String[] cries = {
                "Hobbit cries loudly and sheds a tiny tear.",
                "The Hobbit tries to kick but just trips and whimpers.",
                "A small sniffle and a pathetic hop. No damage done."
        };
        System.out.println(cries[ThreadLocalRandom.current().nextInt(cries.length)]);
    }
}