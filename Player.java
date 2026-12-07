import java.io.Serializable;
import java.util.ArrayList;

public class Player implements Serializable {
    private String name;
    private int score = 0;
    private ArrayList<String> collectedSymbols = new ArrayList<>();

    public Player() { this.name = "Dreamer"; }

    public Player(String name) {
        if (name == null || name.trim().isEmpty()) this.name = "Dreamer";
        else this.name = name;
    }

    public String getName() { 
        return name; } 
    public int getScore() { 
        return score; }
    public void addScore(int points) {
        score += points; }
    public ArrayList<String> getSymbols() {
        return collectedSymbols; }
    public boolean hasNoSymbols()  { 
        return collectedSymbols.isEmpty(); }

    public void clearData() {
        collectedSymbols.clear();
        score = 0;
    }

    public void addSymbol(String symbol) {
        if (symbol != null && !collectedSymbols.contains(symbol))
            collectedSymbols.add(symbol);
    }
}
