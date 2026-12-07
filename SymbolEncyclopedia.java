import java.util.TreeMap;

public class SymbolEncyclopedia {

    TreeMap<String, String> symbol = new TreeMap<>();

    public SymbolEncyclopedia() {
        symbol.put("angel",     "Protection and peace.");
        symbol.put("bird",      "Freedom and hopes.");
        symbol.put("book",      "Learning and knowledge.");
        symbol.put("bridge",    "Transition and connection.");
        symbol.put("butterfly", "Transformation and growth.");
        symbol.put("car",       "Control over life.");
        symbol.put("castle",    "Dreams, ambition and achievement.");
        symbol.put("cat",       "Curiosity and independence.");
        symbol.put("cloud",     "Comfort, imagination and relaxation.");
        symbol.put("crown",     "Leadership and honor.");
        symbol.put("diamond",   "Success, value and inner strength.");
        symbol.put("dog",       "Loyalty and friendship.");
        symbol.put("door",      "New beginnings.");
        symbol.put("flower",    "Beauty, happiness and personal growth.");
        symbol.put("flying",    "Freedom and desire to escape.");
        symbol.put("friend",    "Support, trust and companionship.");
        symbol.put("garden",    "Peace, harmony and abundance.");
        symbol.put("horse",     "Strength, freedom and determination.");
        symbol.put("key",       "Opportunity and solutions.");
        symbol.put("light",     "Clarity, hope and guidance.");
        symbol.put("lion",      "Courage and confidence.");
        symbol.put("mirror",    "Self reflection and identity.");
        symbol.put("money",     "Success and self-worth.");
        symbol.put("moon",      "Mystery and imagination.");
        symbol.put("music",     "Joy, creativity and emotional expression.");
        symbol.put("ocean",     "Deep emotions.");
        symbol.put("pearl",     "Wisdom and hidden beauty.");
        symbol.put("rainbow",   "Hope and success.");
        symbol.put("river",     "Progress and life's journey.");
        symbol.put("ship",      "Adventure and journey.");
        symbol.put("stars",     "Goals and inspiration.");
        symbol.put("sun",       "Positivity and energy.");
        symbol.put("tree",      "Growth and stability.");
        symbol.put("treasure",  "Hidden talents.");
        symbol.put("water",     "Emotions and feelings.");
    }

    public TreeMap<String, String> getAllSymbols() { 
        return symbol; }

    public String getMeaning(String symbolName) {
        if (symbolName == null) return "No symbol collected.";
        String meaning = symbol.getOrDefault(symbolName.toLowerCase(), "Meaning not found.");
        return meaning;
    }
}
