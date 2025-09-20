package model;

public class Microwave extends Appliance {
    private final double capacity; // cubic feet
    private final String roomType; // K or W (Kitchen / Work Site)

    public Microwave(String itemNumber, String brand, int quantity, int wattage, String color,
                     double price, double capacity, String roomType) {
        super(itemNumber, brand, quantity, wattage, color, price);
        this.capacity = capacity;
        this.roomType = roomType;
    }
    public String getRoomType() { return roomType; }

    @Override
    public String toString() {
        String room = switch (roomType.toUpperCase()) {
            case "K", "Kitchen" -> "Kitchen";
            case "W", "Work", "Work Site" -> "Work Site";
            default -> roomType;
        };
        return super.toString() +
               "\nCapacity: " + capacity +
               "\nRoom Type: " + room;
    }
}
