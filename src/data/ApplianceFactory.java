package data;

import model.*;

public final class ApplianceFactory {
    private ApplianceFactory() {}

    public static Appliance fromLine(String line) {
        if (line == null || line.isBlank()) return null;
        String[] p = line.split(";");
        if (p.length < 6) return null;
        String id = p[0];
        char first = id.charAt(0);
        try {
            switch (first) {
                case '1':
                    return new Refrigerator(
                        p[0], p[1], Integer.parseInt(p[2]), Integer.parseInt(p[3]), p[4],
                        Double.parseDouble(p[5]), Integer.parseInt(p[6]),
                        Integer.parseInt(p[7]), Integer.parseInt(p[8])
                    );
                case '2':
                    return new Vacuum(
                        p[0], p[1], Integer.parseInt(p[2]), Integer.parseInt(p[3]), p[4],
                        Double.parseDouble(p[5]), p[6], Integer.parseInt(p[7])
                    );
                case '3':
                    return new Microwave(
                        p[0], p[1], Integer.parseInt(p[2]), Integer.parseInt(p[3]), p[4],
                        Double.parseDouble(p[5]), Double.parseDouble(p[6]), p[7]
                    );
                case '4':
                case '5':
                    return new Dishwasher(
                        p[0], p[1], Integer.parseInt(p[2]), Integer.parseInt(p[3]), p[4],
                        Double.parseDouble(p[5]), p[6], p[7]
                    );
                default:
                    return null;
            }
        } catch (Exception ex) {
            return null;
        }
    }

    public static String toFileLine(Appliance a) {
        if (a instanceof Refrigerator r) {
            return String.join(";", r.getItemNumber(), r.getBrand(), String.valueOf(r.getQuantity()),
                    String.valueOf(r.getWattage()), r.getColor(), String.valueOf(r.getPrice()),
                    String.valueOf(r.getNumberOfDoors()), "0","0").replace(";0;0",
                    ";" + r.toString().replaceAll("(?s).*Height: (\\d+)\\s+Width: (\\d+).*", "$1;$2"));
        }
        if (a instanceof Vacuum v) {
            return String.join(";", v.getItemNumber(), v.getBrand(), String.valueOf(v.getQuantity()),
                    String.valueOf(v.getWattage()), v.getColor(), String.valueOf(v.getPrice()),
                    v.toString().contains("Commercial") ? "Commercial" : "Residential",
                    String.valueOf(v.getBatteryVoltage()));
        }
        if (a instanceof Microwave m) {
            String room = m.getRoomType().startsWith("K") ? "K" : "W";
            String cap = m.toString().replaceAll("(?s).*Capacity: ([0-9.]+).*", "$1");
            return String.join(";", m.getItemNumber(), m.getBrand(), String.valueOf(m.getQuantity()),
                    String.valueOf(m.getWattage()), m.getColor(), String.valueOf(m.getPrice()),
                    cap, room);
        }
        if (a instanceof Dishwasher d) {
            String code = d.getSoundRating();
            return String.join(";", d.getItemNumber(), d.getBrand(), String.valueOf(d.getQuantity()),
                    String.valueOf(d.getWattage()), d.getColor(), String.valueOf(d.getPrice()),
                    d.toString().replaceAll("(?s).*Feature: (.*)\\n.*", "$1"), code);
        }
        return "";
    }
}
