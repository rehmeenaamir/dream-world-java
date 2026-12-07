import javax.swing.*;


public class Game extends JFrame {

  
 

    public Game() {
      
     
        UserProfile.loadPlayer();

        setTitle("Dream World");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(900, 640);
        setLocationRelativeTo(null);
        setResizable(true);

        showWelcome();
        setVisible(true);
    }

  


    public void showWelcome() {
        swap(new WelcomeScreen(this));
    }

     public void showLogin() {
        swap(new LoginScreen(this));
    }

    public void showSignup() {
        swap(new SignupScreen(this));
    }

    public void showMainMenu(UserProfile prof) {
        swap(new MainMenuScreen(this, prof));
    }

    public void showExplore(UserProfile prof) {
        swap(new ExploreScreen(this, prof));
    }

    public void showQuiz(UserProfile prof) {
        swap(new QuizScreen(this, prof));
    }

    public void showEncyclopedia(UserProfile prof) {
        swap(new EncyclopediaScreen(this, prof));
    }

    public void showProfile(UserProfile prof) {
        swap(new ProfileScreen(this, prof));
    }

    private void swap(JPanel panel) {
        setContentPane(panel);
        revalidate();
        repaint();
    }

    // ── Entry point ───────────────────────────────────────────────────────────
    public static void main(String[] args) {
        SwingUtilities.invokeLater(Game::new);
    }
}
