import javax.swing.*;
import java.awt.*;

public class WelcomeScreen extends GradientPanel {

    public WelcomeScreen(Game game) {
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 0, 8, 0);
        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;

       
        JLabel moon = new JLabel("🌙", SwingConstants.CENTER);
        moon.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 52));
        moon.setBorder(BorderFactory.createEmptyBorder(15, 0, 0, 0));
        gbc.gridy = 0;
        add(moon,gbc);

        JLabel title = new JLabel("Dream World", SwingConstants.CENTER);
        title.setFont(Theme.FONT_TITLE);
        title.setForeground(Theme.PURPLE_DARK);
        gbc.gridy = 1;
        add(title, gbc);

        JLabel sub = new JLabel("Unlock the secrets of your dreams ", SwingConstants.CENTER);
        sub.setFont(Theme.FONT_TITLE3);
        sub.setForeground(Theme.TEXT_LIGHT);
        gbc.gridy = 2;
        add(sub, gbc);          


        JLabel footer = new JLabel(" Explore · Discover · Dream  ", SwingConstants.CENTER);
        footer.setFont(Theme.FONT_SMALL);
        footer.setForeground(new Color(150, 100, 190, 130));
        gbc.gridy = 4;
        gbc.insets = new Insets(8, 0, 0, 0);
        add(footer, gbc);
         ProjectThread thread = new ProjectThread(game);
         thread.start();
    }
  
   
}
