/**
 * Represents a Snake in the ark.
 * Snakes have a predefined dominance level of 2.
 */
public class Snake extends Animal {
    private static final int DOMINANCE_LEVEL = 2; // Updated to 2 as per the instructions

    /**
     * Constructs a new Snake with the default dominance level.
     */
    public Snake() {
        super(DOMINANCE_LEVEL);
    }

    /**
     * Creates and returns a copy of this Snake.
     *
     * @return a clone of this Snake instance
     */
    @Override
    public Snake clone() {
        return (Snake) super.clone();
    }
}