import javax.swing.*;
import java.awt.*;

public class MainMenuScreen extends GradientPanel {

    public MainMenuScreen(Game game, UserProfile prof) {
        setLayout(new BorderLayout());

        // ── Top bar ───────────────────────────────────────────────────────────
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setOpaque(false);
        topBar.setBorder(BorderFactory.createEmptyBorder(20, 60, 10, 60));

        JPanel leftTop = new JPanel(new GridLayout(2, 1, 0, 2));
        leftTop.setOpaque(false);
        JLabel titleLbl = new JLabel("Dream World");
        titleLbl.setFont(Theme.FONT_TITLE2);
        titleLbl.setForeground(Theme.PURPLE_DARK);
        JLabel welcomeLbl = new JLabel("Welcome back, " + prof.getPlayerName() +"!");
        welcomeLbl.setFont(Theme.FONT_BOLD);
        welcomeLbl.setForeground(Theme.TEXT_LIGHT);
        leftTop.add(titleLbl);
        leftTop.add(welcomeLbl);
        PurpleButton logoutBtn = new PurpleButton("Logout", true);
       logoutBtn.setPreferredSize(new Dimension(65, 24));
logoutBtn.setMaximumSize(new Dimension(65, 24));
logoutBtn.setMinimumSize(new Dimension(65, 24));
        
        logoutBtn.addActionListener(e -> {
            UserProfile.savePlayer();
            game.showLogin();
        });

        topBar.add(leftTop, BorderLayout.WEST);
        topBar.add(logoutBtn, BorderLayout.EAST);
        add(topBar, BorderLayout.NORTH);

            // ── Stats card ────────────────────────────────────────────────────────
        JPanel center = new JPanel();
        center.setOpaque(false);
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.setBorder(BorderFactory.createEmptyBorder(0, 60, 20, 60));

        GlassPanel statsCard = new GlassPanel(18);
        statsCard.setLayout(new GridLayout(1, 2, 0, 0));
        statsCard.setMaximumSize(new Dimension(Integer.MAX_VALUE, 80));
        statsCard.setBorder(BorderFactory.createEmptyBorder(12, 30, 12, 30));

        statsCard.add(statBlock("Score",   String.valueOf(prof.getPlayer().getScore())));
        statsCard.add(statBlock("Symbols", String.valueOf(prof.getPlayer().getSymbols().size())));

        center.add(Box.createVerticalStrut(10));
        center.add(statsCard);
        center.add(Box.createVerticalStrut(18));

        // ── Menu items ────────────────────────────────────────────────────────
        String[][] items = {
            { "🌌", "Explore Dreams",  "Enter a dream story and make choices"     },
            { "🎯", "Dream Quiz",      "Test your knowledge of dream symbols"      },
            { "🔮", "Encyclopedia",    "Browse all dream symbol meanings"          },
            { "👤", "My Profile",      "View your stats and collected symbols"     },
        };

        JPanel grid = new JPanel(new GridLayout(2, 2, 12, 12));
grid.setOpaque(false);

for (String[] item : items) {
    grid.add(menuCard(item[0], item[1], item[2], game, prof));
}

center.add(grid, BorderLayout.CENTER);
        add(center, BorderLayout.CENTER);

    }
    /** One stat block (label + value). */
    private JPanel statBlock(String label, String value) {
        JPanel p = new JPanel(new GridLayout(2, 1, 0, 2));
        p.setOpaque(false);
        JLabel val = new JLabel(value, SwingConstants.CENTER);
        val.setFont(new Font("Segoe UI", Font.BOLD, 26));
        val.setForeground(Theme.PURPLE);
        JLabel lbl = new JLabel(label, SwingConstants.CENTER);
        lbl.setFont(Theme.FONT_SMALL);
        lbl.setForeground(Theme.TEXT_LIGHT);
        p.add(val); p.add(lbl);
        return p;
    }

    /** One clickable menu row card. */
  private JPanel menuCard(String icon, String title, String desc,
                        Game game, UserProfile prof) {
    GlassPanel card = new GlassPanel(16);
    card.setLayout(new BorderLayout());
    card.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

    // ── Inner content panel (centered) ────────────────────────────────
    JPanel inner = new JPanel();
    inner.setLayout(new BoxLayout(inner, BoxLayout.Y_AXIS));
    inner.setOpaque(false);
    inner.setBorder(BorderFactory.createEmptyBorder(14, 18, 14, 18));

    JLabel iconLbl = new JLabel(icon);
    iconLbl.setFont(new Font("Segoe UI Symbol", Font.PLAIN, 32));
    iconLbl.setAlignmentX(Component.CENTER_ALIGNMENT);

    JLabel titleLbl = new JLabel(title);
    titleLbl.setFont(Theme.FONT_BOLD);
    titleLbl.setForeground(Theme.TEXT);
    titleLbl.setAlignmentX(Component.CENTER_ALIGNMENT);

    JLabel descLbl = new JLabel(desc);
    descLbl.setFont(Theme.FONT_SMALL);
    descLbl.setForeground(Theme.TEXT_LIGHT);
    descLbl.setAlignmentX(Component.CENTER_ALIGNMENT);

    inner.add(Box.createVerticalGlue());
    inner.add(iconLbl);
    inner.add(Box.createVerticalStrut(8));
    inner.add(titleLbl);
    inner.add(Box.createVerticalStrut(4));
    inner.add(descLbl);
    inner.add(Box.createVerticalGlue());

    card.add(inner, BorderLayout.CENTER);

    card.addMouseListener(new java.awt.event.MouseAdapter() {
        public void mouseClicked(java.awt.event.MouseEvent e) {
            switch (title) {
                case "Explore Dreams": game.showExplore(prof);     break;
                case "Dream Quiz":     game.showQuiz(prof);         break;
                case "Encyclopedia":   game.showEncyclopedia(prof); break;
                case "My Profile":     game.showProfile(prof);      break;
            }
        }
        public void mouseEntered(java.awt.event.MouseEvent e) { card.repaint(); }
        public void mouseExited (java.awt.event.MouseEvent e) { card.repaint(); }
    });

    return card;
}}