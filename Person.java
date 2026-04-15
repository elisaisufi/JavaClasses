public class Person implements Speed {
    @Override
    public void isFast(double speed) {
        System.out.println("The person is walking at " + speed + " km/h.");
    }
}
