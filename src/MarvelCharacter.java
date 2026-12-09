// kind of a constructor for the Marvel Character

public abstract class MarvelCharacter implements Rank {
    private final String name;
    private final String alignment; // "hero" or "villain"
    private final String home; // Earth, Asgard, etc.
    private final PowerStats stats;

    public MarvelCharacter(String name, String alignment, String home, PowerStats stats) {
        this.name = name;
        this.alignment = alignment;
        this.home = home;
        this.stats = stats;
    }

    public String getAlignment() {
        return alignment;
    }

    @Override
    public PowerStats getPowerStats() {
        return stats;
    }

    @Override
    public int getTotalScore() {
        return stats.getTotalScore();
    }

    public String toJson() {
        return String.format("{\"name\": \"%s\", \"alignment\": \"%s\", \"home\": \"%s\", \"stats\": %s}",
                name, getAlignment(), home, stats.toJson());
    }
}