// kind of a constructor for the Villian
// not necessary to have this but in case we want to separate the heroes from the villians

public class Villian extends MarvelCharacter {
    public Villian(String name, String alignment, String home, PowerStats stats) {
        super(name, alignment, home, stats);
    }

    @Override
    public String getAlignment() {
        return "villian";
    }
}
