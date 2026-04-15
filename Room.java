public class Room {

    int size;
    double pricePerMeter;
    boolean isFurnished;
    String roomColor;
    String roomType;

    // Constructor with parameters
    public Room(int size, double pricePerMeter, boolean isFurnished, String roomColor, String roomType) {
        this.size = size;
        this.pricePerMeter = pricePerMeter;
        this.isFurnished = isFurnished;
        this.roomColor = roomColor;
        this.roomType = roomType;
    }

    // Getter
    public int getSize() {
        return size;
    }

    public double getPricePerMeter() {
        return pricePerMeter;
    }

    public boolean isFurnished() {
        return isFurnished;
    }

    public String getRoomColor() {
        return roomColor;
    }

    public String getRoomType() {
        return roomType;
    }

    // Setter
    public void setSize(int size) {
        this.size = size;
    }

    public void setPricePerMeter(double pricePerMeter) {
        if(pricePerMeter >= 0) {
            this.pricePerMeter = pricePerMeter;
        }
        else {
            System.out.println("The price cannot be negative.");
        }
    }

    public void setFurnished(boolean furnished) {
        isFurnished = furnished;
    }

    public void setRoomColor(String roomColor) {
        this.roomColor = roomColor;
    }

    public void setRoomType(String roomType) {
        this.roomType = roomType;
    }
}
