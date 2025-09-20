package app;

import model.*;
import java.io.*;
import java.nio.file.*;
import java.util.*;

public class ModernAppliancesApp {

    private final Path dataPath = Paths.get("resources", "appliances.txt");
    private final List<Appliance> items = new ArrayList<>();
    private final Map<String, String[]> rawById = new HashMap<>();
    private final BufferedReader in = new BufferedReader(new InputStreamReader(System.in));

    public static void main(String[] args) {
        new ModernAppliancesApp().run();
    }

    private void run() {
        load();
        boolean running = true;
        while (running) {
            System.out.println("\nWelcome to Modern Appliances!");
            System.out.println("How may we assist you?");
            System.out.println("1 – Check out appliance");
            System.out.println("2 – Find appliances by brand");
            System.out.println("3 – Display appliances by type");
            System.out.println("4 – Produce random appliance list");
            System.out.println("5 – Save & exit");
            String choice = prompt("Enter option: ");
            switch (choice) {
                case "1" -> checkout();
                case "2" -> searchByBrand();
                case "3" -> displayByType();
                case "4" -> randomList();
                case "5" -> { save(); running = false; }
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private void checkout() {
        String id = prompt("Enter the item number of an appliance: ");
        Appliance a = items.stream()
                .filter(x -> x.getItemNumber().equals(id))
                .findFirst().orElse(null);
        if (a == null) {
            System.out.println("No appliances found with that item number.");
            return;
        }
        if (a.checkoutOne()) {
            String[] tokens = rawById.get(a.getItemNumber());
            if (tokens != null && tokens.length > 2) tokens[2] = String.valueOf(a.getQuantity());
            System.out.println("Appliance \"" + id + "\" has been checked out.");
        } else {
            System.out.println("The appliance is not available to be checked out.");
        }
    }

    private void searchByBrand() {
        String brand = prompt("Enter brand to search for: ").toLowerCase();
        List<Appliance> matches = new ArrayList<>();
        for (Appliance a : items) {
            if (a.getBrand().toLowerCase().equals(brand)) matches.add(a);
        }
        if (matches.isEmpty()) {
            System.out.println("No matching appliances found.");
            return;
        }
        System.out.println("Matching Appliances:");
        for (Appliance a : matches) {
            System.out.println(a.toString());
            System.out.println();
        }
    }

    private void displayByType() {
        System.out.println("Appliance Types");
        System.out.println("1 – Refrigerators");
        System.out.println("2 – Vacuums");
        System.out.println("3 – Microwaves");
        System.out.println("4 – Dishwashers");
        String opt = prompt("Enter type of appliance: ");
        switch (opt) {
            case "1" -> {
                int doors = promptInt("Enter number of doors: 2 (double door), 3 (three doors) or 4 (four doors): ");
                System.out.println("Matching refrigerators:");
                for (Appliance a : items) {
                    if (a instanceof Refrigerator r && r.getNumberOfDoors() == doors) {
                        System.out.println(r.toString());
                        System.out.println();
                    }
                }
            }
            case "2" -> {
                int v = promptInt("Enter battery voltage value. 18 V (low) or 24 V (high): ");
                System.out.println("Matching vacuums:");
                for (Appliance a : items) {
                    if (a instanceof Vacuum vc && vc.getBatteryVoltage() == v) {
                        System.out.println(vc.toString());
                        System.out.println();
                    }
                }
            }
            case "3" -> {
                String rt = prompt("Room where the microwave will be installed: K (kitchen) or W (work site): ").toUpperCase();
                rt = rt.startsWith("K") ? "K" : "W";
                System.out.println("Matching microwaves:");
                for (Appliance a : items) {
                    if (a instanceof Microwave m) {
                        String mRt = m.getRoomType().toUpperCase().startsWith("K") ? "K" : "W";
                        if (mRt.equals(rt)) {
                            System.out.println(m.toString());
                            System.out.println();
                        }
                    }
                }
            }
            case "4" -> {
                String code = prompt("Sound rating (Qt/Qr/Qu/M): ");
                System.out.println("Matching dishwashers:");
                for (Appliance a : items) {
                    if (a instanceof Dishwasher d && d.getSoundRating().equalsIgnoreCase(code)) {
                        System.out.println(d.toString());
                        System.out.println();
                    }
                }
            }
            default -> {}
        }
    }

    private void randomList() {
        int n = promptInt("Enter number of appliances: ");
        List<Appliance> copy = new ArrayList<>(items);
        Collections.shuffle(copy);
        System.out.println("Random appliances:");
        for (int i = 0; i < Math.min(n, copy.size()); i++) {
            System.out.println(copy.get(i).toString());
            System.out.println();
        }
    }

    private void load() {
        items.clear();
        rawById.clear();
        try {
            if (!Files.exists(dataPath)) {
                System.out.println("Data file not found: " + dataPath);
                return;
            }
            try (BufferedReader br = Files.newBufferedReader(dataPath)) {
                String line;
                while ((line = br.readLine()) != null) {
                    line = line.trim();
                    if (line.isEmpty()) continue;
                    String[] tokens = line.split(";");
                    Appliance a = parseLine(tokens);
                    if (a != null) {
                        items.add(a);
                        rawById.put(a.getItemNumber(), tokens);
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading data file: " + e.getMessage());
        }
    }

    private void save() {
        try {
            Files.createDirectories(dataPath.getParent());
            try (BufferedWriter bw = Files.newBufferedWriter(dataPath)) {
                for (Appliance a : items) {
                    String[] p = rawById.get(a.getItemNumber());
                    if (p != null && p.length > 2) {
                        p[2] = String.valueOf(a.getQuantity());
                        bw.write(String.join(";", p));
                    } else {
                        bw.write(minimalLine(a));
                    }
                    bw.newLine();
                }
            }
        } catch (IOException e) {
            System.out.println("Error writing data file: " + e.getMessage());
        }
    }

    private static Appliance parseLine(String[] p) {
        if (p.length < 6) return null;
        char t = p[0].charAt(0);
        try {
            switch (t) {
                case '1':
                    if (p.length < 9) return null;
                    return new Refrigerator(p[0], p[1],
                            Integer.parseInt(p[2]), Integer.parseInt(p[3]), p[4],
                            Double.parseDouble(p[5]), Integer.parseInt(p[6]),
                            Integer.parseInt(p[7]), Integer.parseInt(p[8]));
                case '2':
                    if (p.length < 8) return null;
                    return new Vacuum(p[0], p[1],
                            Integer.parseInt(p[2]), Integer.parseInt(p[3]), p[4],
                            Double.parseDouble(p[5]), p[6], Integer.parseInt(p[7]));
                case '3':
                    if (p.length < 8) return null;
                    return new Microwave(p[0], p[1],
                            Integer.parseInt(p[2]), Integer.parseInt(p[3]), p[4],
                            Double.parseDouble(p[5]), Double.parseDouble(p[6]), p[7]);
                case '4':
                case '5':
                    if (p.length < 8) return null;
                    return new Dishwasher(p[0], p[1],
                            Integer.parseInt(p[2]), Integer.parseInt(p[3]), p[4],
                            Double.parseDouble(p[5]), p[6], p[7]);
                default:
                    return null;
            }
        } catch (Exception e) {
            return null;
        }
    }

    private static String minimalLine(Appliance a) {
        return String.join(";", a.getItemNumber(), a.getBrand(),
                String.valueOf(a.getQuantity()), String.valueOf(a.getWattage()),
                a.getColor(), String.valueOf(a.getPrice()));
    }

    private String prompt(String msg) {
        try {
            System.out.print(msg);
            String s = in.readLine();
            return s == null ? "" : s.trim();
        } catch (IOException e) {
            return "";
        }
    }

    private int promptInt(String msg) {
        while (true) {
            try { return Integer.parseInt(prompt(msg)); }
            catch (NumberFormatException e) { System.out.println("Enter a valid number."); }
        }
    }
}

