public class Plane implements Speed {
    @Override
    public void isFast(double speed) {
        System.out.println("The plane is flying at " + speed + " km/h.");
    }
}