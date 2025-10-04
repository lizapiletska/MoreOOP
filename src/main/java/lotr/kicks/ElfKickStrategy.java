package lotr.kicks;

import lotr.Character;

public class ElfKickStrategy implements KickStrategy {
    /**
     * Implements the Elf's kick logic:
     * - Kill everybody weaker than him (power < Elf's power).
     * - Otherwise, decrease the opponent's power by 1.
     */
    @Override
    public void kick(Character kicker, Character opponent) {
        if (opponent.getPower() < kicker.getPower()) {
            // Kill everybody weaker than him (set HP to 0)
            System.out.println("The Elf deems the opponent unworthy (Power: " + opponent.getPower() + ") and kills them instantly!");
            opponent.setHp(0);
        } else {
            // Otherwise, decrease the power of character by 1
            opponent.setPower(opponent.getPower() - 1);
            System.out.println("The Elf's kick was powerful, but only managed to lower "
                    + opponent.getClass().getSimpleName() + "'s power to " + opponent.getPower());
        }
    }
}