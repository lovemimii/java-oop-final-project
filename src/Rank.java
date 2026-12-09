// This interface is to organize the ranks we want to have for the characters, if we want to have ranks for the characters
// It will include the method to get the total score for each character

public interface Rank {
    PowerStats getPowerStats();

    default int getTotalScore() {
        return getPowerStats().getTotalScore();
     }

}
