public class Car implements Speed {

    private int yearOfProduction;
    private double price;
    private boolean isNew;
    private String carColor;
    private String brand;

    // Parameter constructor
    public Car(int yearOfProduction, double price, boolean isNew, String carColor, String brand) {
        this.yearOfProduction = yearOfProduction;
        this.price = price;
        this.isNew = isNew;
        this.carColor = carColor;
        this.brand = brand;
    }

    // No parameter constructor
    public Car() {
    }

    // Getter
    public int getYear() {
        return yearOfProduction;
    }

    public double getPrice() {
        return price;
    }

    public boolean isNew() {
        return isNew;
    }

    public String getCarColor() {
        return carColor;
    }

    public String getBrand() {
        return brand;
    }

    // Setter
    public void setYearOfProduction(int yearOfProduction) {
        this.yearOfProduction = yearOfProduction;
    }

    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        }
        else {
            System.out.println("The price cannot be negative.");
        }
    }

    public void setNew(boolean aNew) {
        this.isNew = isNew();
    }

    public void setCarColor(String carColor) {
        this.carColor = carColor;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    // implemented from interface Speed
    @Override
    public void isFast(double speed) {
        System.out.println("The car is driving withs speed: " + speed + " km/h.");
    }
}
