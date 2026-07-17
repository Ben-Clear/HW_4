/**
 * Represents a Zebra in the ark.
 * Zebras have a predefined dominance level of 1.
 */
public class Zebra extends Animal {
    private static final int DOMINANCE_LEVEL = 1;

    /**
     * Constructs a new Zebra with the default dominance level.
     */
    public Zebra() {
        super(DOMINANCE_LEVEL);
    }

    /**
     * Creates and returns a copy of this Zebra.
     */
    @Override
    public Zebra clone() {
        return (Zebra) super.clone();
    }
}