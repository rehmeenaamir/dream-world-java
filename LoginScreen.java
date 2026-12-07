import javax.swing.*;
import java.awt.*;

public class LoginScreen extends GradientPanel {

    public LoginScreen(Game game) {
        setLayout(new GridBagLayout());
        GridBagConstraints g = new GridBagConstraints();
        g.gridx = 0; g.fill = GridBagConstraints.HORIZONTAL; g.insets = new Insets(6, 0, 6, 0);

        JLabel title = new JLabel("Login", SwingConstants.CENTER);
        title.setFont(Theme.FONT_TITLE);
        title.setForeground(Theme.PURPLE_DARK);
        g.gridy = 0; add(title, g);

        JLabel sub = new JLabel("Welcome back, dreamer", SwingConstants.CENTER);
        sub.setFont(Theme.FONT_TITLE3);
        sub.setForeground(Theme.TEXT_LIGHT);
        g.gridy = 1; add(sub, g);

        GlassPanel card = new GlassPanel(22);
        card.setLayout(new GridBagLayout());
        card.setPreferredSize(new Dimension(360, 300));
        GridBagConstraints cg = new GridBagConstraints();
        cg.gridx = 0; cg.fill = GridBagConstraints.HORIZONTAL; cg.insets = new Insets(5, 10, 5, 10);

        // Username
        JLabel uLabel = new JLabel("Username");
        uLabel.setFont(Theme.FONT_SMALL); uLabel.setForeground(Theme.TEXT_LIGHT);
        cg.gridy = 0; card.add(uLabel, cg);
        StyledField userField = new StyledField(20);
        userField.setPreferredSize(new Dimension(300, 36));
        cg.gridy = 1; card.add(userField, cg);

        // Password
        JLabel pLabel = new JLabel("Password");
        pLabel.setFont(Theme.FONT_SMALL);
        pLabel.setForeground(Theme.TEXT_LIGHT);
        cg.gridy = 2; card.add(pLabel, cg);
        StyledPasswordField passField = new StyledPasswordField(20);
        passField.setPreferredSize(new Dimension(300, 36));
        cg.gridy = 3; card.add(passField, cg);

        // Error label
        JLabel errLabel = new JLabel(" ", SwingConstants.CENTER);
        errLabel.setFont(Theme.FONT_SMALL); errLabel.setForeground(new Color(180, 30, 30));
        cg.gridy = 4; card.add(errLabel, cg);

        // Buttons row
        JPanel btnRow = new JPanel(new GridLayout(1, 2, 10, 0));
        btnRow.setOpaque(false);
     
        PurpleButton login = new PurpleButton("Login", false);
      
        login.setPreferredSize(new Dimension(130, 40));
      
        btnRow.add(login);
        cg.gridy = 5; cg.insets = new Insets(10, 10, 5, 10);
        card.add(btnRow, cg);

        // Sign-up link
        JLabel link = new JLabel("No account? Sign up", SwingConstants.CENTER);
        link.setFont(Theme.FONT_SMALL); 
        link.setForeground(Theme.PURPLE);
        link.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        cg.gridy = 6; cg.insets = new Insets(2, 10, 10, 10);
        card.add(link, cg);

        g.gridy = 2; g.insets = new Insets(20, 0, 0, 0);
        add(card, g);

        // Actions
       
        link.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) { game.showSignup(); }
        });
        login.addActionListener(e -> {
            String user = userField.getText().trim();
            String pass = new String(passField.getPassword()).trim();
            if (user.isEmpty() || pass.isEmpty()) { errLabel.setText("Please fill in all fields."); return; }
            UserProfile prof = UserProfile.loginWithCredentials(user, pass);
            if (prof != null) { game.showMainMenu(prof); }
            else { errLabel.setText("Wrong username or password."); }
        });
    }
}
