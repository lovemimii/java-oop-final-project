// kind of a constructor for the Villian
// not necessary to have this but in case we want to separate the heroes from the villians

public class Villain extends MarvelCharacter {
    private final String threatLevel; // optional, can be null

    // Constructor for the Villain class
    public Villain(String name, String alignment, String home, PowerStats stats, String civilianName, String image, String civilianImage, String threatLevel) {
        super(name, alignment, home, stats, civilianName, image, civilianImage);
        this.threatLevel = threatLevel;
    }

    // Override the getAlignment method to return "Villain"
    @Override
    public String getAlignment() {
        return "villain";
    }

    // Getter for the threatLevel field
    @Override
    public String getTraitDetail() {
        return threatLevel;
    }
}
