// kind of a constructor for the Marvel Character

public abstract class MarvelCharacter implements Rank {
    private final String name;
    private final String alignment; // "hero" or "villain"
    private final String home; // Earth, Asgard, etc.
    private final PowerStats stats;
    private final String civilianName; // optional, can be null
    private final String image;
    private final String civilianImage; // optional, can be null

    public MarvelCharacter(String name, String alignment, String home, PowerStats stats, String civilianName, String image, String civilianImage) {
        this.name = name;
        this.alignment = alignment;
        this.home = home;
        this.stats = stats;
        this.civilianName = civilianName;
        this.image = image;
        this.civilianImage = civilianImage;
    }

    public String getAlignment() {
        return alignment;
    }

    public PowerStats getPowerStats() {
        return stats;
    }

    public String getCivilianName() {
        return civilianName;
    }

    public String getImage() {
        return image;
    }

    public String getCivilianImage() {
        return civilianImage;
    }

    public abstract String getTraitDetail();

    @Override
    public int getTotalScore() {
        return stats.getTotalScore();
    }

    public String toJson() {
        return String.format("{\"name\": \"%s\", \"alignment\": \"%s\", \"home\": \"%s\", \"stats\": %s, \"civilianName\": %s, \"image\": \"%s\", \"civilianImage\": %s, \"traitDetail\": %s}",
                name,
                getAlignment(),
                home,
                stats.toJson(),
                civilianName == null ? "null" : "\"" + civilianName + "\"",
                image == null ? "null" : image,
                civilianImage == null ? "null" : "\"" + civilianImage + "\"",
                getTraitDetail() == null ? "null" : "\"" + getTraitDetail() + "\"");
    }
}