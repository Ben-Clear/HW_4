public class Snake extends Animal {
    private static final int DOMINANCE_LEVEL = 2; // Updated to 2 as per the instructions

    public Snake() {
        super(DOMINANCE_LEVEL);
    }

    @Override
    public Snake clone() {
        return (Snake) super.clone();
    }
}