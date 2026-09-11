package assignment2;

public class GameConfiguration {
    private int maxGuesses = 12;
    private int pegLength = 4;
    private char[] legalColors = {'B', 'G', 'O', 'P', 'R', 'Y'};

    public int getMaxGuesses() { return maxGuesses; }
    public void setMaxGuesses(int maxGuesses) { this.maxGuesses = maxGuesses; }

    public int getPegLength() { return pegLength; }
    public void setPegLength(int pegLength) { this.pegLength = pegLength; }

    public char[] getLegalColors() { return legalColors; }
    public void setLegalColors(char[] legalColors) { this.legalColors = legalColors; }

    public boolean isValidColor(char c) {
        for (char color : legalColors) {
            if (color == c) return true;
        }
        return false;
    }
}