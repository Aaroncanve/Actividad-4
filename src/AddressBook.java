import java.io.*;
import java.nio.file.*;
import java.util.*;

public class AddressBook {
    private final Map<String, String> contacts = new HashMap<>();
    private final Path filePath;

    public AddressBook(String fileName) {
        this.filePath = Paths.get(fileName);
    }


    public void load() throws IOException {
        contacts.clear();
        if (!Files.exists(filePath)) {

            Files.createFile(filePath);
            return;
        }
        try (BufferedReader br = Files.newBufferedReader(filePath)) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                String[] parts = line.split(",", 2);
                if (parts.length == 2) {
                    String number = parts[0].trim();
                    String name   = parts[1].trim();
                    if (!number.isEmpty() && !name.isEmpty()) {
                        contacts.put(number, name);
                    }
                }
            }
        }
    }


    public void save() throws IOException {
        try (BufferedWriter bw = Files.newBufferedWriter(filePath)) {
            for (Map.Entry<String, String> e : contacts.entrySet()) {
                bw.write(e.getKey() + "," + e.getValue());
                bw.newLine();
            }
        }
    }


    public String list() {
        if (contacts.isEmpty()) return "Contactos:\n(agenda vacía)\n";
        StringBuilder sb = new StringBuilder("Contactos:\n");

        contacts.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .forEach(e -> sb.append("{").append(e.getKey()).append("} : {")
                        .append(e.getValue()).append("}\n"));
        return sb.toString();
    }


    public boolean create(String number, String name) {
        boolean existed = contacts.containsKey(number);
        contacts.put(number, name);
        return !existed;
    }


    public boolean delete(String number) {
        return contacts.remove(number) != null;
    }
}
