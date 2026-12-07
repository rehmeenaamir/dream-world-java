import javax.swing.*;
import java.awt.*;

/**
 * Base JPanel that paints the dreamy pastel gradient background.
 * All screens extend this instead of JPanel.
 */
public class GradientPanel extends JPanel {

    public GradientPanel() {
        setOpaque(false);
        setLayout(null);
    }

    public GradientPanel(LayoutManager lm) {
        setOpaque(false);
        setLayout(lm);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                            RenderingHints.VALUE_ANTIALIAS_ON);
        // Three-stop gradient: top-pink → mid-lavender → bottom-blue
        int w = getWidth(), h = getHeight();
        g2.setPaint(new GradientPaint(0, 0, Theme.BG_TOP, w, h, Theme.BG_BOT));
        g2.fillRect(0, 0, w, h);

        // Soft decorative blobs
        g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.18f));
        g2.setColor(new Color(200, 140, 255));
        g2.fillOval(-60, -60, 280, 280);

        g2.setColor(new Color(255, 180, 230));
        g2.fillOval(w - 200, h - 200, 260, 260);

        g2.setColor(new Color(180, 220, 255));
        g2.fillOval(w / 2, h / 3, 200, 200);

        g2.dispose();
        super.paintComponent(g);
    }
}
