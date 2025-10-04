import lotr.Character;
import lotr.CharacterFactory;
import lotr.GameManager;

/**
 * Main application entry point for the Heroes Game.
 * Demonstrates the use of the CharacterFactory and GameManager classes.
 * * NOTE: The 'package lotr;' declaration was removed and explicit imports were
 * added to resolve the issue where this file's path did not correspond to the
 * declared package, assuming this file remains directly under the 'java' folder.
 */
public class Demo {
    public static void main(String[] args) {
        System.out.println("--- Starting Heroes Game Demonstration ---");

        // 1. Initialize Factory and Manager
        CharacterFactory factory = new CharacterFactory();
        GameManager manager = new GameManager();

        try {
            // 2. Create two random characters using the factory
            Character c1 = factory.createCharacter();
            Character c2 = factory.createCharacter();

            // 3. Start the fight
            manager.fight(c1, c2);

        } catch (RuntimeException e) {
            // Catches errors related to reflection failure in CharacterFactory
            System.err.println("\n--- ERROR ---");
            System.err.println("Failed to start game due to internal error: " + e.getMessage());
        }

        System.out.println("\n--- Demonstration Finished ---");
    }
}
