package lotr;

public class GameManager {

    /**
     * Provides a fight between two characters and explains via command line
     * what happens during the fight, until one or both of the characters are defeated.
     *
     * @param c1 The first character.
     * @param c2 The second character.
     */
    public void fight(Character c1, Character c2) {
        System.out.println("==================================================");
        System.out.println("A New Battle Begins!");
        System.out.println("Character 1: " + c1);
        System.out.println("Character 2: " + c2);
        System.out.println("==================================================");

        int turn = 1;

        // Determine who goes first (randomly chosen)
        Character attacker = (Math.random() < 0.5) ? c1 : c2;
        Character defender = (attacker == c1) ? c2 : c1;

        System.out.println(attacker.getClass().getSimpleName() + " starts first!");

        // Battle loop
        while (c1.isAlive() && c2.isAlive()) {
            System.out.println("\n--- Turn " + turn + " ---");

            // Attacker kicks defender
            attacker.kick(defender);

            if (!defender.isAlive()) {
                System.out.println("BAM!" + defender.getClass().getSimpleName() + " is defeated!");
                break;
            }

            // Swap roles for the next round
            Character temp = attacker;
            attacker = defender;
            defender = temp;
            turn++;
        }

        // Final result
        System.out.println("\n==================================================");
        if (c1.isAlive()) {
            System.out.println("WINNER: " + c1.getClass().getSimpleName() + " (" + c1.getHp() + " HP remaining)");
            System.out.println("LOSER: " + c2.getClass().getSimpleName());
        } else if (c2.isAlive()) {
            System.out.println("WINNER: " + c2.getClass().getSimpleName() + " (" + c2.getHp() + " HP remaining)");
            System.out.println("LOSER: " + c1.getClass().getSimpleName());
        } else {
            System.out.println("DRAW: Both characters have fallen!");
        }
        System.out.println("==================================================");
    }
}