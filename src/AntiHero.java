// kind of a constructor for the Anti-Hero
// not necessary to have this but in case we want to separate the heroes from the villians

public class AntiHero extends MarvelCharacter {
    private final String greyArea; // optional, can be null

    // Constructor for the AntiHero class
    public AntiHero(String name, String alignment, String home, PowerStats stats, String civilianName, String image, String civilianImage, String greyArea) {
        super(name, alignment, home, stats, civilianName, image, civilianImage);
        this.greyArea = greyArea;
    }

    // Override the getAlignment method to return "Anti-Hero"
    @Override
    public String getAlignment() {
        return "antihero";
    }

    // Getter for the greyArea field
    @Override
    public String getTraitDetail() {
        return greyArea;
    }

}
