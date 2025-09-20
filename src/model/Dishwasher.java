package model;

public class Dishwasher extends Appliance {
    private final String feature;
    private final String soundRating; // Qt,Qr,Qu,M

    public Dishwasher(String itemNumber, String brand, int quantity, int wattage, String color,
                      double price, String feature, String soundRating) {
        super(itemNumber, brand, quantity, wattage, color, price);
        this.feature = feature;
        this.soundRating = soundRating;
    }
    public String getSoundRating() { return soundRating; }

    @Override
    public String toString() {
        String sr = switch (soundRating) {
            case "Qt" -> "Quietest";
            case "Qr" -> "Quieter";
            case "Qu" -> "Quiet";
            case "M"  -> "Moderate";
            default -> soundRating;
        };
        return super.toString() +
               "\nFeature: " + feature +
               "\nSoundRating: " + sr;
    }
}
