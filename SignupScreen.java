import javax.swing.*;
import java.awt.*;

public class SignupScreen extends GradientPanel {

    public SignupScreen(Game game) {
        setLayout(new GridBagLayout());
        GridBagConstraints g = new GridBagConstraints();
        g.gridx = 0; g.fill = GridBagConstraints.HORIZONTAL; g.insets = new Insets(6, 0, 6, 0);

        JLabel title = new JLabel("Create Account", SwingConstants.CENTER);
        title.setFont(Theme.FONT_TITLE);
        title.setForeground(Theme.PURPLE_DARK);
        g.gridy = 0; add(title, g);

        JLabel sub = new JLabel("Begin your dream journey", SwingConstants.CENTER);
        sub.setFont(Theme.FONT_TITLE3);
        sub.setForeground(Theme.TEXT_LIGHT);
        g.gridy = 1; add(sub, g);

        GlassPanel card = new GlassPanel(22);
        card.setLayout(new GridBagLayout());
        card.setPreferredSize(new Dimension(360, 310));
        GridBagConstraints cg = new GridBagConstraints();
        cg.gridx = 0; cg.fill = GridBagConstraints.HORIZONTAL; cg.insets = new Insets(5, 10, 5, 10);

        JLabel uLabel = new JLabel("Choose a username");
        uLabel.setFont(Theme.FONT_SMALL); uLabel.setForeground(Theme.TEXT_LIGHT);
        cg.gridy = 0; card.add(uLabel, cg);
        StyledField userField = new StyledField(20);
        userField.setPreferredSize(new Dimension(300, 36));
        cg.gridy = 1; card.add(userField, cg);

        JLabel pLabel = new JLabel("Create a password");
        pLabel.setFont(Theme.FONT_SMALL); pLabel.setForeground(Theme.TEXT_LIGHT);
        cg.gridy = 2; card.add(pLabel, cg);
        StyledPasswordField passField = new StyledPasswordField(20);
        passField.setPreferredSize(new Dimension(300, 36));
        cg.gridy = 3; card.add(passField, cg);

        JLabel errLabel = new JLabel(" ", SwingConstants.CENTER);
        errLabel.setFont(Theme.FONT_SMALL); errLabel.setForeground(new Color(180, 30, 30));
        cg.gridy = 4; card.add(errLabel, cg);

        JPanel btnRow = new JPanel(new GridLayout(1, 2, 10, 0));
        btnRow.setOpaque(false);
       
        PurpleButton signUp = new PurpleButton("Sign Up", false);
        signUp.setPreferredSize(new Dimension(130, 40));
       
        btnRow.add(signUp);
        cg.gridy = 5; cg.insets = new Insets(10, 10, 5, 10);
        card.add(btnRow, cg);

        JLabel link = new JLabel("Have an account? Login", SwingConstants.CENTER);
        link.setFont(Theme.FONT_SMALL); link.setForeground(Theme.PURPLE);
        link.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        cg.gridy = 6; cg.insets = new Insets(2, 10, 10, 10);
        card.add(link, cg);

        g.gridy = 2; g.insets = new Insets(20, 0, 0, 0);
        add(card, g);

      
        link.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent e) { 
                game.showLogin(); }
        });
        signUp.addActionListener(e -> {
            String user = userField.getText().trim();
            String pass = new String(passField.getPassword()).trim();
            String result = UserProfile.signUp(user, pass);
            if (result.equals("OK")) {
                UserProfile prof = UserProfile.loginWithCredentials(user, pass);
                game.showMainMenu(prof);
            } else {
                errLabel.setText(result);
            }
        });
    }
}
