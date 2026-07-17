/**
 * Represents a Lion in the ark.
 * Lions have a predefined dominance level of 4.
 */
public class Lion extends Animal {
    private static final int DOMINANCE_LEVEL = 4;

    /**
     * Constructs a new Lion with the default dominance level.
     */
    public Lion() {
        super(DOMINANCE_LEVEL);
    }

    /**
     * Creates and returns a copy of this Lion.
     *
     * @return a clone of this Lion instance
     */
    @Override
    public Lion clone() {
        return (Lion) super.clone();
    }
}