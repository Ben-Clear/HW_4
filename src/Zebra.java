public class Zebra extends Animal {
    private static final int DOMINANCE_LEVEL = 1;

    public Zebra() {
        super(DOMINANCE_LEVEL);
    }

    @Override
    public Zebra clone() {
        return (Zebra) super.clone();
    }
}