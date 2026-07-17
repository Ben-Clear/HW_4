/**
 * Represents a Monkey in the ark.
 * Monkeys have a predefined dominance level of 3.
 */
public class Monkey extends Animal {
    private static final int DOMINANCE_LEVEL = 3;

    /**
     * Constructs a new Monkey with the default dominance level.
     */
    public Monkey() {
        super(DOMINANCE_LEVEL);
    }

    /**
     * Creates and returns a copy of this Monkey.
     *
     * @return a clone of this Monkey instance
     */
    @Override
    public Monkey clone() {
        return (Monkey) super.clone();
    }
}