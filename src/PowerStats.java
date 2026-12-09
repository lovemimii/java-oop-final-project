// to organize the stats we want to have (and possibly display) for the characters
// will include things like strength, speed, durability, power, combat, and intelligence
// will use the data from the CSV file to create the stats for each character
// will contain the methods to get the stats for each character + the method to return the overall score for each character

public class PowerStats {
    private final int intelligence;
    private final int strength;
    private final int speed;
    private final int durability;
    private final int power;
    private final int combat;

    public PowerStats(int intelligence, int strength, int speed, int durability, int power, int combat) {
        this.intelligence = clamp(intelligence);
        this.strength = clamp(strength);
        this.speed = clamp(speed);
        this.durability = clamp(durability);
        this.power = clamp(power);
        this.combat = clamp(combat);
    }

    private int clamp(int value) {
        return Math.max(0, Math.min(100, value));
    }

    public int getTotalScore() {
        return intelligence + strength + speed + durability + power + combat;
    }

    public int getIntelligence() {
        return intelligence;
    }
    
    public int getStrength() {
        return strength;
    }

    public int getSpeed() {
        return speed;
    }

    public int getDurability() {
        return durability;
    }

    public int getPower() {
        return power;
    }

    public int getCombat() {
        return combat;
    }

    public String toJson() {
        return String.format("{\"intelligence\": %d, \"strength\": %d, \"speed\": %d, \"durability\": %d, \"power\": %d, \"combat\": %d, \"totalScore\": %d}",
                intelligence, strength, speed, durability, power, combat, getTotalScore());
    }

}
