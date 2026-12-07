import java.io.*;
import java.util.ArrayList;

public class UserProfile implements Serializable {

    private String playerName;
    private String password;
    private Player player;
    private static ArrayList<UserProfile> allProfiles = new ArrayList<>();

    public UserProfile() {}

    public UserProfile(Player player, String password) {
        this.player = player;
        this.playerName = player.getName();
        this.password = password;
    }

    public String getPlayerName() { return playerName; }

    public Player getPlayer() {
        if (player == null) player = new Player(playerName);
        return player;
    }

    public static String signUp(String username, String password) {
        if (username == null || username.trim().isEmpty())
            return "Username cannot be empty.";
        if (password == null || password.trim().isEmpty())
            return "Password cannot be empty.";
        for (UserProfile p : allProfiles)
            if (p.playerName.equalsIgnoreCase(username.trim()))
                return "Username already taken!";
        Player newPlayer = new Player(username.trim());
        UserProfile newProfile = new UserProfile(newPlayer, password.trim());
        allProfiles.add(newProfile);
        savePlayer();
        return "OK";
    }

    // ── GUI login ─────────────────────────────────────────────────────────────
    public static UserProfile loginWithCredentials(String username, String password) {
        for (UserProfile p : allProfiles)
            if (p.playerName.equals(username.trim())
                    && p.password.equals(password.trim()))
                return p;
        return null;
    }

    public void showProfile() {
        System.out.println("Name: " + playerName +
                " | Score: " + getPlayer().getScore() +
                " | Symbols: " + getPlayer().getSymbols().size());
    }

   
    @SuppressWarnings("unchecked")
    public static void loadPlayer() {
        try (ObjectInputStream ois =
                new ObjectInputStream(new FileInputStream("profile.ser"))) {
            allProfiles = (ArrayList<UserProfile>) ois.readObject();
        } catch (IOException | ClassNotFoundException ex) {
            allProfiles = new ArrayList<>();
        }
    }

    public static void savePlayer() {
        try (ObjectOutputStream oos =
                new ObjectOutputStream(new FileOutputStream("profile.ser"))) {
            oos.writeObject(allProfiles);
        } catch (IOException ex) {
            System.out.println(ex.toString());
        }
    }

    public static ArrayList<UserProfile> getAllProfiles() {
        return allProfiles; }
}
