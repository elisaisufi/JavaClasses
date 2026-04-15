public class Main {

    public static void main(String[] args) {

        /* Krijoni 3 klasa te ndryshme (Lule, Makine, Dhome). Tek secila klase shkruani properties per
klasen (variabla, metoda getter/setter, konstruktore). Krijoni nga nje objekt per secilin dhe
printoni nga nje karakteristike per secilin ne metoden main. */

        Flower flower = new Flower(2.99, true, "Red", "Rose");
        Car car = new Car(2015, 25000, false, "Black", "BMW");
        Room room = new Room(15, 1000, false, "Beige", "Bedroom");

        System.out.println("Flower price is: " + flower.getPrice());
        System.out.println("The car brand is: " + car.getBrand());
        System.out.println("The room is furnished: " + room.isFurnished());

        // Krijoni nje klase abstrakte, nje metode abstrakte. Trashegoni kete klase dhe implementoni metoden abstrakte.
        FitnessClass boxing = new Boxing();
        FitnessClass yoga = new Yoga();

        boxing.doExercise();
        yoga.doExercise();

        /* Krijoni nje interface Shpejtesi. Tek inteface shtoni nje metode ecenMeShpejtesi dhe
implementojeni ne 3 klasa te ndryshme Makina, Avioni, Person. */
        Speed car1 = new Car();
        Speed plane = new Plane();
        Speed person = new Person();

        car1.isFast(100);
        plane.isFast(800);
        person.isFast(4.5);

        /* Zgjidhni nje koncept secili (te ndryshem si psh Vehicle) dhe krijoni klasen. Me pas
trashegojeni. Krijoni objekte ne main. */

        Dog dog = new Dog();

        dog.name = "Max";
        dog.breed = "Golden Retriever";

        System.out.println(dog.name + " is a " + dog.breed);
        dog.eat();   // inherited method
        dog.bark();  // its own method
    }

}
