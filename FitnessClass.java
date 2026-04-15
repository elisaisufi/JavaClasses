public abstract class FitnessClass {

    protected String name;
    protected int duration;

    public FitnessClass(String name, int duration) {
        this.name = name;
        this.duration = duration;
    }

    // Abstract method which will be overriden by classes Yoga and Boxing
    public abstract void doExercise();
}
