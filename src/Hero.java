// kind of a constructor for the Hero
// not necessary to have this but in case we want to separate the heroes from the villians

public class Hero extends MarvelCharacter {
    private final String teamAlignment; // optional, can be null

    // Constructor for the Hero class
    public Hero(String name, String alignment, String home, PowerStats stats, String civilianName, String image, String civilianImage, String teamAlignment) {
        super(name, alignment, home, stats, civilianName, image, civilianImage);
        this.teamAlignment = teamAlignment;
    }

    // Override the getAlignment method to return "Hero"
    @Override
    public String getAlignment() {
        return "hero";
    }

    // Getter for the teamAlignment field
    @Override
    public String getTraitDetail() {
        return teamAlignment;
    }

}
