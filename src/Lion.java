public class Lion extends Animal {
    private static final int DOMINANCE_LEVEL = 4;


    public Lion() {
        super(DOMINANCE_LEVEL);
    }

    @Override
    public Lion clone() {
        return (Lion) super.clone();
    }
}