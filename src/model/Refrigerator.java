package model;

public class Refrigerator extends Appliance {
    private final int numberOfDoors; // 2,3,4
    private final int height; // inches
    private final int width;  // inches

    public Refrigerator(String itemNumber, String brand, int quantity, int wattage, String color,
                        double price, int numberOfDoors, int height, int width) {
        super(itemNumber, brand, quantity, wattage, color, price);
        this.numberOfDoors = numberOfDoors;
        this.height = height;
        this.width = width;
    }
    public int getNumberOfDoors() { return numberOfDoors; }

    @Override
    public String toString() {
        String doorLabel = switch (numberOfDoors) {
            case 2 -> "Double Door";
            case 3 -> "Three Doors";
            case 4 -> "Four Doors";
            default -> String.valueOf(numberOfDoors);
        };
        return super.toString() +
               "\nNumber of Doors: " + doorLabel +
               "\nHeight: " + height +
               "\nWidth: " + width;
    }
}
