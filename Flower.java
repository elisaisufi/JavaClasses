public class Flower {

    private double price;
    private boolean isFresh;
    private String flowerColor;
    private String flowerType;

    // Constructor with parameters
    public Flower(double price, boolean isFresh, String flowerColor, String flowerType) {
        this.price = price;
        this.isFresh = isFresh;
        this.flowerColor = flowerColor;
        this.flowerType = flowerType;
    }

    // Getter
    public double getPrice() {
        return price;
    }

    public boolean isFresh() {
        return isFresh;
    }

    public String getFlowerColor() {
        return flowerColor;
    }

    public String getFlowerType() {
        return flowerType;
    }

    // Setter
    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        }
        else {
            System.out.println("The price cannot be negative.");
        }
    }

    public void setIsFresh(boolean isFresh) {
        this.isFresh = isFresh();
    }
    public void setFlowerColor(String flowerColor) {
        this.flowerColor = flowerColor;
    }

    public void setFlowerType(String flowerType) {
        this.flowerType = flowerType;
    }

}
