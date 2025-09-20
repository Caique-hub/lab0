package model;

public class Vacuum extends Appliance {
    private final String grade;           // Residential / Commercial
    private final int batteryVoltage;     // 18 or 24

    public Vacuum(String itemNumber, String brand, int quantity, int wattage, String color,
                  double price, String grade, int batteryVoltage) {
        super(itemNumber, brand, quantity, wattage, color, price);
        this.grade = grade;
        this.batteryVoltage = batteryVoltage;
    }
    public int getBatteryVoltage() { return batteryVoltage; }

    @Override
    public String toString() {
        String lv = (batteryVoltage == 18 ? "Low" : batteryVoltage == 24 ? "High" : String.valueOf(batteryVoltage));
        return super.toString() +
               "\nGrade: " + grade +
               "\nBattery Voltage: " + lv;
    }
}
