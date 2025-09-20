package data;

import model.Appliance;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

public class ApplianceRepository {
    private final List<Appliance> items = new ArrayList<>();
    private final Path dataPath;

    public ApplianceRepository(Path dataPath) {
        this.dataPath = dataPath;
    }

    public List<Appliance> getAll() { return items; }

    public void load() {
        items.clear();
        try (BufferedReader br = Files.newBufferedReader(dataPath, StandardCharsets.UTF_8)) {
            String line;
            while ((line = br.readLine()) != null) {
                Appliance a = ApplianceFactory.fromLine(line.trim());
                if (a != null) items.add(a);
            }
        } catch (IOException e) {
            System.out.println("Error reading data file: " + e.getMessage());
        }
    }

    public void save() {
        try (BufferedWriter bw = Files.newBufferedWriter(dataPath, StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING)) {
            for (Appliance a : items) {
                String line = ApplianceFactory.toFileLine(a);
                if (line != null && !line.isBlank()) {
                    bw.write(line);
                    bw.newLine();
                }
            }
        } catch (IOException e) {
            System.out.println("Error writing data file: " + e.getMessage());
        }
    }

    public Optional<Appliance> findByItemNumber(String id) {
        return items.stream().filter(a -> a.getItemNumber().equals(id)).findFirst();
    }

    public List<Appliance> findByBrand(String brand) {
        String needle = brand.toLowerCase();
        List<Appliance> out = new ArrayList<>();
        for (Appliance a : items) {
            if (a.getBrand().toLowerCase().equals(needle)) out.add(a);
        }
        return out;
    }
}
