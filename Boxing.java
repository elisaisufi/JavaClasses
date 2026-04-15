class Boxing extends FitnessClass {
    public Boxing() {
        super("Boxing", 60);
    }

    // Abstract method
    @Override
    public void doExercise() {
        System.out.println("Start with dynamic streching.");
        System.out.println("Fast punches to test coordination.");
    }
}
