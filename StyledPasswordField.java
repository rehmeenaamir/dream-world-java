import javax.swing.*;
import java.awt.*;

public class StyledPasswordField extends JPasswordField {
    public StyledPasswordField(int cols) {
        super(cols);
        setFont(Theme.FONT_PLAIN);
        setForeground(Theme.TEXT);
        setBackground(new Color(255, 255, 255, 200));
        setOpaque(true);
        setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(149, 53, 200, 100), 2, true),
            BorderFactory.createEmptyBorder(6, 10, 6, 10)
        ));
    }
}
