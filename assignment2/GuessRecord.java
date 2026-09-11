package assignment2;

public class GuessRecord {
    private final String guess;
    private final String feedback;

    public GuessRecord(String guess, String feedback) {
        this.guess = guess;
        this.feedback = feedback;
    }

    public String getGuess() { return guess; }
    public String getFeedback() { return feedback; }
}