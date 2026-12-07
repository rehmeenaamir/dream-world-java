import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class EncyclopediaScreen extends GradientPanel {

    public EncyclopediaScreen(Game game, UserProfile prof) {
        setLayout(new BorderLayout());

        // Top bar
        JPanel topBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 40, 14));
        topBar.setOpaque(false);
        PurpleButton back = new PurpleButton("← Back", true);
        back.addActionListener(e -> game.showMainMenu(prof));
        JLabel title = new JLabel("Dream Encyclopedia");
        title.setFont(Theme.FONT_TITLE2);
        title.setForeground(Theme.PURPLE_DARK);
        topBar.add(back);
        topBar.add(title);
        add(topBar, BorderLayout.NORTH);

        // Search bar
        StyledField search = new StyledField(15);
        search.setPreferredSize(new Dimension(200, 36));
        
        
        // This panel forces the search field to keep its natural size
        JPanel searchContainer = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        searchContainer.setPreferredSize(new Dimension(220, 40));
        searchContainer.setOpaque(false);
        searchContainer.add(search);
        

        JPanel searchRow = new JPanel(new BorderLayout(8, 0));
        searchRow.setOpaque(false);
        searchRow.setBorder(BorderFactory.createEmptyBorder(10, 40, 10, 40));
        searchRow.setPreferredSize(new Dimension(Integer.MAX_VALUE, 50));
searchRow.setMinimumSize(new Dimension(0, 50));
        
        JLabel searchIcon = new JLabel("Search ");
         searchIcon.setForeground(Theme.PURPLE_DARK);
        
        // Put the icon and the container into a sub-panel so they align nicely together
        JPanel combinedSearch = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        combinedSearch.setOpaque(false);
        combinedSearch.add(searchIcon);
        combinedSearch.add(searchContainer);       

        // Center everything in the search row wrapper
        searchRow.add(combinedSearch, BorderLayout.CENTER);
        
        

        // Symbol grid
        JPanel grid = new JPanel(new WrapLayout(FlowLayout.LEFT, 12, 10));
        grid.setOpaque(false);
        grid.setBorder(BorderFactory.createEmptyBorder(0, 40, 20, 32));

        SymbolEncyclopedia enc = new SymbolEncyclopedia();
        TreeMap<String, String> all = enc.getAllSymbols();

        Runnable buildGrid = () -> {
            grid.removeAll();
            String filter = search.getText().toLowerCase().trim();
            for (Map.Entry<String, String> entry : all.entrySet()) {
                if (!filter.isEmpty() && !entry.getKey().contains(filter)) 
                    continue;
                grid.add(symCard(entry.getKey(), entry.getValue()));
            }
            grid.revalidate();
            grid.repaint();
        };

        buildGrid.run();
        search.addKeyListener(new KeyAdapter() {
            public void keyReleased(KeyEvent e) { buildGrid.run(); }
        });

        JScrollPane scroll = new JScrollPane(grid);
        scroll.setOpaque(false);
        scroll.getViewport().setOpaque(false);
        scroll.setBorder(null);
        scroll.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        scroll.getVerticalScrollBar().setUnitIncrement(16);

        JPanel center = new JPanel(new BorderLayout());
        center.setBorder(BorderFactory.createEmptyBorder(8, 0, 0, 0));
        center.setOpaque(false);
        center.add(searchRow, BorderLayout.NORTH);
        center.add(scroll, BorderLayout.CENTER);       
        add(center, BorderLayout.CENTER);
    }
    @Override

protected void paintComponent(Graphics g) {
    Graphics2D g2 = (Graphics2D) g.create();
    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
    int w = getWidth(), h = getHeight();
    g2.setPaint(new GradientPaint(0, 0, Theme.BG_TOP, w, h, Theme.BG_BOT));
    g2.fillRect(0, 0, w, h);
    g2.dispose();
}

    private GlassPanel symCard(String symbol, String meaning) {
        GlassPanel card = new GlassPanel(14);
        card.setLayout(new BorderLayout(0, 4));
        card.setBorder(BorderFactory.createEmptyBorder(12, 14, 12, 14));
        card.setPreferredSize(new Dimension(190, 80));

        String cap = symbol.substring(0,1).toUpperCase() + symbol.substring(1);
        JLabel name = new JLabel(cap);
        name.setFont(Theme.FONT_BOLD);
        name.setForeground(Theme.PURPLE_DARK);

        JTextArea desc = new JTextArea(meaning);
        desc.setFont(Theme.FONT_SMALL);
        desc.setForeground(Theme.TEXT_LIGHT);
        desc.setOpaque(false);
        desc.setEditable(false);
        desc.setLineWrap(true);
        desc.setWrapStyleWord(true);
        desc.setFocusable(false);

        card.add(name, BorderLayout.NORTH);
        card.add(desc, BorderLayout.CENTER);
        return card;
    }

    /** Flow layout that wraps properly. */
    static class WrapLayout extends FlowLayout {
        WrapLayout(int align, int hgap, int vgap) { super(align, hgap, vgap); }
        public Dimension preferredLayoutSize(Container target) {
            return layoutSize(target, true);
        }
        public Dimension minimumLayoutSize(Container target) {
            return layoutSize(target, false);
        }
        private Dimension layoutSize(Container target, boolean preferred) {
            synchronized (target.getTreeLock()) {
                int targetWidth = target.getSize().width;
                if (targetWidth == 0) targetWidth = Integer.MAX_VALUE;
                int hgap = getHgap(), vgap = getVgap();
                Insets insets = target.getInsets();
                int maxWidth = targetWidth - (insets.left + insets.right + hgap * 2);
                Dimension dim = new Dimension(0, 0);
                int rowWidth = 0, rowHeight = 0;
                for (Component m : target.getComponents()) {
                    if (m.isVisible()) {
                        Dimension d = preferred ? m.getPreferredSize() : m.getMinimumSize();
                        if (rowWidth + d.width > maxWidth) {
                            dim.width = Math.max(dim.width, rowWidth);
                            dim.height += rowHeight + vgap;
                            rowWidth = d.width + hgap;
                            rowHeight = d.height;
                        } else {
                            rowWidth += d.width + hgap;
                            rowHeight = Math.max(rowHeight, d.height);
                        }
                    }
                }
                dim.width = Math.max(dim.width, rowWidth);
                dim.height += rowHeight + insets.top + insets.bottom + vgap * 2;
                return dim;
            }
        }
    }
}
