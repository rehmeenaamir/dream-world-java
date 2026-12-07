import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class ProfileScreen extends GradientPanel {

    public ProfileScreen(Game game, UserProfile prof) {
        setLayout(new BorderLayout());

        // Top bar
        JPanel topBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 40, 14));
        topBar.setOpaque(false);
        PurpleButton back = new PurpleButton("← Back", true);
        back.addActionListener(e -> game.showMainMenu(prof));
        JLabel titleLbl = new JLabel("My Profile");
        titleLbl.setFont(Theme.FONT_TITLE2);
        titleLbl.setForeground(Theme.PURPLE_DARK);
        topBar.add(back);
        topBar.add(titleLbl);
        add(topBar, BorderLayout.NORTH);

        JPanel center = new JPanel();
        center.setOpaque(false);
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.setBorder(BorderFactory.createEmptyBorder(0, 40, 30, 60));

        // Avatar + name card
        GlassPanel avatarCard = new GlassPanel(20);
        avatarCard.setLayout(new GridBagLayout());
        avatarCard.setMaximumSize(new Dimension(Integer.MAX_VALUE, 130));
        avatarCard.setBorder(BorderFactory.createEmptyBorder(16, 40, 16, 24));
        GridBagConstraints cg = new GridBagConstraints();
        cg.insets = new Insets(4, 14, 4, 14);

        // Circle avatar
        JLabel avatar = new JLabel(String.valueOf(prof.getPlayerName().charAt(0)).toUpperCase(), SwingConstants.CENTER) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setPaint(new GradientPaint(0,0,new Color(212,179,245),getWidth(),getHeight(),new Color(245,179,224)));
                g2.fillOval(0,0,getWidth(),getHeight());
                g2.dispose();
                super.paintComponent(g);
            }
        };
        avatar.setFont(new Font("Segoe UI", Font.BOLD, 26));
        avatar.setForeground(Color.WHITE);
        avatar.setPreferredSize(new Dimension(64, 64));
        avatar.setOpaque(false);
        cg.gridx = 0; cg.gridy = 0; cg.gridheight = 2; avatarCard.add(avatar, cg);

        cg.gridheight = 1; cg.gridx = 1;
        JLabel nameL = new JLabel(prof.getPlayerName());
        nameL.setFont(new Font("Segoe UI", Font.BOLD, 20));
        nameL.setForeground(Theme.PURPLE_DARK);
        cg.gridy = 0; avatarCard.add(nameL, cg);

        JLabel roleL = new JLabel("Dream Explorer");
        roleL.setFont(Theme.FONT_SMALL);
        roleL.setForeground(Theme.TEXT_LIGHT);
        cg.gridy = 1; avatarCard.add(roleL, cg);

        // Stats inline
        cg.gridx = 2; cg.gridy = 0; cg.gridheight = 2; cg.insets = new Insets(0,30,0,0);
        JPanel statsInline = new JPanel(new GridLayout(1, 2, 30, 0));
        statsInline.setOpaque(false);
        statsInline.add(statBlock("Score",   String.valueOf(prof.getPlayer().getScore())));
        statsInline.add(statBlock("Symbols", String.valueOf(prof.getPlayer().getSymbols().size())));
        avatarCard.add(statsInline, cg);

        center.add(avatarCard);
        center.add(Box.createVerticalStrut(16));

        // Symbol collection card
        GlassPanel symCard = new GlassPanel(18);
        symCard.setLayout(new BorderLayout(0, 10));
        symCard.setBorder(BorderFactory.createEmptyBorder(16, 20, 16, 20));
        symCard.setMaximumSize(new Dimension(Integer.MAX_VALUE, 999));

        JLabel symTitle = new JLabel("Symbol Collection");
        symTitle.setFont(Theme.FONT_BOLD);
        symTitle.setForeground(Theme.PURPLE_DARK);

        ArrayList<String> symbols = prof.getPlayer().getSymbols();
        JPanel symList = new JPanel();
        symList.setOpaque(false);
        symList.setLayout(new BoxLayout(symList, BoxLayout.Y_AXIS));

        SymbolEncyclopedia enc = new SymbolEncyclopedia();

        if (symbols.isEmpty()) {
            JLabel empty = new JLabel("No symbols collected yet. Go explore dreams!");
            empty.setFont(Theme.FONT_PLAIN);
            empty.setForeground(Theme.TEXT_LIGHT);
            symList.add(empty);
        } else {
            for (String sym : symbols) {
                JPanel row = new JPanel(new BorderLayout(14, 0));
                row.setOpaque(false);
                row.setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(149,53,200,50), 1, true),
                    BorderFactory.createEmptyBorder(8, 14, 8, 14)
                ));
                row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));

                String capSym = sym.substring(0,1).toUpperCase() + sym.substring(1);
                JLabel nameLbl = new JLabel(capSym);
                nameLbl.setFont(Theme.FONT_BOLD);
                nameLbl.setForeground(Theme.PURPLE_DARK);
                nameLbl.setPreferredSize(new Dimension(110, 24));

                JLabel meaningLbl = new JLabel(enc.getMeaning(sym));
                meaningLbl.setFont(Theme.FONT_SMALL);
                meaningLbl.setForeground(Theme.TEXT_LIGHT);

                row.add(nameLbl, BorderLayout.WEST);
                row.add(meaningLbl, BorderLayout.CENTER);
                symList.add(row);
                symList.add(Box.createVerticalStrut(6));
            }
        }

        symCard.add(symTitle, BorderLayout.NORTH);
        symCard.add(symList, BorderLayout.CENTER);

        if (!symbols.isEmpty()) {
            PurpleButton resetBtn = new PurpleButton("Reset Progress");
            
            resetBtn.addActionListener(e -> {
                int confirm = JOptionPane.showConfirmDialog(this,
                        "Are you sure you want to reset all progress?",
                        "Confirm Reset", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    prof.getPlayer().clearData();
                    UserProfile.savePlayer();
                    game.showProfile(prof);
                }
            });
            symCard.add(resetBtn, BorderLayout.SOUTH);
        }

        center.add(symCard);

        JScrollPane scroll = new JScrollPane(center);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        scroll.setBorder(null);
        scroll.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        add(scroll, BorderLayout.CENTER);
    }

    private JPanel statBlock(String label, String value) {
        JPanel p = new JPanel(new GridLayout(2, 1, 0, 2));
        p.setOpaque(false);
        JLabel val = new JLabel(value, SwingConstants.CENTER);
        val.setFont(new Font("Segoe UI", Font.BOLD, 24));
        val.setForeground(Theme.PURPLE);
        JLabel lbl = new JLabel(label, SwingConstants.CENTER);
        lbl.setFont(Theme.FONT_SMALL);
        lbl.setForeground(Theme.TEXT_LIGHT);
        p.add(val); p.add(lbl);
        return p;
    }
}
