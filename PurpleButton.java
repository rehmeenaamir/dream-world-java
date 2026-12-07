import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * A rounded purple button with hover and press effects.
 * Pass secondary=true for an outlined variant.
 */
public class PurpleButton extends JButton {

    private boolean secondary;
    private boolean hovered = false;
    private boolean pressed = false;

    public PurpleButton(String text) { this(text, false); }

    public PurpleButton(String text, boolean secondary) {
        super(text);
        this.secondary = secondary;
        setFont(Theme.FONT_BTN);
        setForeground(secondary ? Theme.PURPLE : Theme.WHITE);
        setContentAreaFilled(false);
        setBorderPainted(false);
        setFocusPainted(false);
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        setOpaque(false);

        addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { hovered = true;  repaint(); }
            public void mouseExited (MouseEvent e) { hovered = false; repaint(); }
            public void mousePressed(MouseEvent e) { pressed = true;  repaint(); }
            public void mouseReleased(MouseEvent e){ pressed = false; repaint(); }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                            RenderingHints.VALUE_ANTIALIAS_ON);

        int w = getWidth(), h = getHeight();

        if (secondary) {
            // Outline style
            Color bg = pressed ? new Color(149, 53, 200, 60)
                     : hovered ? new Color(149, 53, 200, 40)
                               : new Color(149, 53, 200, 20);
            g2.setColor(bg);
            g2.fillRoundRect(0, 0, w, h, h, h);
            g2.setColor(Theme.PURPLE);
            g2.setStroke(new BasicStroke(2f));
            g2.drawRoundRect(1, 1, w - 2, h - 2, h, h);
        } else {
            // Filled style
            Color bg = pressed ? Theme.PURPLE_DARK
                     : hovered ? Theme.PURPLE_HOVER
                               : Theme.PURPLE;
            g2.setColor(bg);
            g2.fillRoundRect(0, 0, w, h, h, h);
        }

        // Label
        g2.setFont(getFont());
        g2.setColor(getForeground());
        FontMetrics fm = g2.getFontMetrics();
        int tx = (w - fm.stringWidth(getText())) / 2;
        int ty = (h + fm.getAscent() - fm.getDescent()) / 2;
        g2.drawString(getText(), tx, ty);

        g2.dispose();
    }

    @Override
    public Dimension getPreferredSize() {
        FontMetrics fm = getFontMetrics(getFont());
        int tw = fm.stringWidth(getText());
        return new Dimension(tw + 48, 40);
    }
}
