class Yoga extends FitnessClass {
    public Yoga() {
        super("Yoga" , 45);
    }

    // Abstract method
    @Override
    public void doExercise() {
        System.out.println("Start with breathing exercises.");
        System.out.println("Do static streching.");
    }
}
