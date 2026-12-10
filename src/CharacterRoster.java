// This class is to organize the characters we want to have in our roster
// It will be reading the CSV file and creating the characters based on the data in the file
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class CharacterRoster {
    private final List<MarvelCharacter> characters = new ArrayList<>();

    public CharacterRoster() {
        loadFromCSV("characters.csv");
    }

    private void loadFromCSV(String fileName) {
        try (InputStream is = CharacterRoster.class.getResourceAsStream(fileName)) {
            if (is == null) {
                System.err.println("Could not find " + fileName);
                return;
            }

            List<String> lines = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))
                    .lines()
                    .toList();

            for (int i = 0; i < lines.size(); i++) {
                String trimmed = lines.get(i).trim();

                // Skip empty lines and comments
                if (trimmed.isEmpty() || trimmed.startsWith("#")) continue;

                try {
                    String[] parts = trimmed.split(",", -1);
                    if (parts.length < 13) {
                        System.err.println("Invalid line in CSV at line " + (i + 1) + ": expected 13 fields, got " + parts.length);
                        continue;
                    }

                    String alignment = parts[0].trim();
                    String name = parts[1].trim();
                    String home = parts[2].trim();
                    PowerStats stats = new PowerStats(
                            Integer.parseInt(parts[3].trim()), // Intellligence
                            Integer.parseInt(parts[4].trim()), // Strength
                            Integer.parseInt(parts[5].trim()), // Speed
                            Integer.parseInt(parts[6].trim()), // Durability
                            Integer.parseInt(parts[7].trim()), // Power
                            Integer.parseInt(parts[8].trim()) // Combat
                    );               
                    String civilianName = parts[9].trim().isEmpty() ? null : parts[9].trim();
                    String image = parts[10].trim().isEmpty() ? null : parts[10].trim();
                    String civilianImage = parts[11].trim().isEmpty() ? null : parts[11].trim();
                    String traitDetail = parts.length > 12 ? parts[12].trim() : null;

                if (alignment.equalsIgnoreCase("Hero")) {
                    characters.add(new Hero(name, "hero", home, stats, civilianName, image, civilianImage, traitDetail));
                }
                else if (alignment.equalsIgnoreCase("Villain")) {
                    characters.add(new Villain(name, "villain", home, stats, civilianName, image, civilianImage, traitDetail));
                }
                else if (alignment.equalsIgnoreCase("antihero")) {
                    characters.add(new AntiHero(name, "antihero", home, stats, civilianName, image, civilianImage, traitDetail));
                }
                else {
                    System.err.println("Unknown alignment '" + alignment + "' at line " + (i + 1) + ": " + alignment);
                } }
                catch (NumberFormatException e) {
            System.err.println("Invalid Stats Number on CSV row " + (i + 1) + ": " + trimmed);
        }
            }
        } catch (Exception e) {
            System.err.println("Error reading CSV: " + e.getMessage());
        }
    }

    public List<MarvelCharacter> getAllCharacters() {
        return Collections.unmodifiableList(characters);
    }

    public List<MarvelCharacter> getByAlignment(String alignment) {
        return characters.stream()
                .filter(c -> c.getAlignment().equalsIgnoreCase(alignment))
                .toList();
    }
}
