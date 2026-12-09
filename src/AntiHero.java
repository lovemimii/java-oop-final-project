// kind of a constructor for the Villian
// not necessary to have this but in case we want to separate the heroes from the villians

public class AntiHero extends MarvelCharacter {
    public AntiHero(String name, String alignment, String home, PowerStats stats, String civilianName, String image, String civilianImage) {
        super(name, alignment, home, stats, civilianName, image, civilianImage);
    }

    @Override
    public String getAlignment() {
        return "Anti-Hero";
    }
}
