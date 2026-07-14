public class Tiger extends Animal {
    private static final int DOMINANCE_LEVEL = 4;

    public Tiger() {
        super(DOMINANCE_LEVEL);
    }

    @Override
    public Tiger clone() {
        return (Tiger) super.clone();
    }
}