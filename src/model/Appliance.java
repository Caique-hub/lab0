package model;

public abstract class Appliance {
    protected final String itemNumber;  // 9 digits; first digit = type
    protected final String brand;
    protected int quantity;
    protected final int wattage;
    protected final String color;
    protected final double price;

    protected Appliance(String itemNumber, String brand, int quantity,
                        int wattage, String color, double price) {
        this.itemNumber = itemNumber;
        this.brand = brand;
        this.quantity = quantity;
        this.wattage = wattage;
        this.color = color;
        this.price = price;
    }

    public String getItemNumber() { return itemNumber; }
    public String getBrand() { return brand; }
    public int getQuantity() { return quantity; }
    public int getWattage() { return wattage; }
    public String getColor() { return color; }
    public double getPrice() { return price; }

    public boolean checkoutOne() {
        if (quantity > 0) { quantity--; return true; }
        return false;
    }

    @Override
    public String toString() {
        return "Item Number: " + itemNumber +
               "\nBrand: " + brand +
               "\nQuantity: " + quantity +
               "\nWattage: " + wattage +
               "\nColor: " + color +
               "\nPrice: " + (price % 1 == 0 ? String.valueOf((int)price) : String.valueOf(price));
    }
}
