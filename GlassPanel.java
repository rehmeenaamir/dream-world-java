import javax.swing.*;
import java.awt.*;

/**
 * A rounded-corner "glass card" panel used throughout the UI.
 */
public class GlassPanel extends JPanel {

    private int radius;

    public GlassPanel(int radius) {
        this.radius = radius;
        setOpaque(false);
        setLayout(new BorderLayout());
    }

    public GlassPanel() { this(20); }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                            RenderingHints.VALUE_ANTIALIAS_ON);

        // Fill
        g2.setColor(Theme.GLASS_BG);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), radius, radius);

        // Border
        g2.setColor(Theme.GLASS_BORDER);
        g2.setStroke(new BasicStroke(1.5f));
        g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);

        g2.dispose();
        super.paintComponent(g);
    }
}
