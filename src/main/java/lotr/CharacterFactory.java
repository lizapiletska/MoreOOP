package lotr;

import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * What type of pattern is used in CharacterFactory?
 * The CharacterFactory uses the **Simple Factory Pattern**.
 * The implementation uses **Reflection** to dynamically discover and instantiate
 * all concrete subclasses of Character found in the lotr.characters package.
 */
public class CharacterFactory {
    private final Random random = new Random();
    private final List<Class<? extends Character>> characterClasses;

    public CharacterFactory() {
        // Dynamically load character classes using reflection
        this.characterClasses = loadCharacterClasses();
    }

    private List<Class<? extends Character>> loadCharacterClasses() {
        List<Class<? extends Character>> classes = new ArrayList<>();
        String[] classNames = {"Hobbit", "Elf", "King", "Knight"};
        String packageName = "lotr.characters.";

        for (String className : classNames) {
            try {
                Class<?> cls = Class.forName(packageName + className);
                if (Character.class.isAssignableFrom(cls) && !cls.isInterface()) {
                    classes.add((Class<? extends Character>) cls);
                }
            } catch (ClassNotFoundException e) {
                System.err.println("Warning: Character class not found: " + packageName + className);
            }
        }
        return classes;
    }

    /**
     * Creates and returns a random instance of any existing character using reflection.
     */
    public Character createCharacter() {
        if (characterClasses.isEmpty()) {
            throw new IllegalStateException("No character classes found to instantiate.");
        }

        // 1. Choose a random character class
        Class<? extends Character> randomClass = characterClasses.get(
                random.nextInt(characterClasses.size())
        );

        try {
            // 2. Get the default (no-argument) constructor
            Constructor<? extends Character> constructor = randomClass.getDeclaredConstructor();
            // 3. Instantiate the character
            return constructor.newInstance();
        } catch (NoSuchMethodException | IllegalAccessException |
                 InvocationTargetException | InstantiationException e) {
            // This block handles errors if a character class doesn't have a default constructor
            // or if instantiation fails.
            throw new RuntimeException("Failed to instantiate character: " + randomClass.getSimpleName(), e);
        }
    }
}