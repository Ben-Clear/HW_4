    public class Monkey extends Animal {
    private static final int DOMINANCE_LEVEL = 3;

    public Monkey() {
        super(DOMINANCE_LEVEL);
    }

    @Override
    public Monkey clone() {
        return (Monkey) super.clone();
    }
}