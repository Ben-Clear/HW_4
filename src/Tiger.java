/**
 * Represents a Tiger in the ark.
 * Tigers have a predefined dominance level of 4.
 */
public class Tiger extends Animal {
    private static final int DOMINANCE_LEVEL = 4;

    /**
     * Constructs a new Tiger with the default dominance level.
     */
    public Tiger() {
        super(DOMINANCE_LEVEL);
    }

    /**
     * Creates and returns a copy of this Tiger.
     *
     * @return a clone of this Tiger instance
     */
    @Override
    public Tiger clone() {
        return (Tiger) super.clone();
    }
}