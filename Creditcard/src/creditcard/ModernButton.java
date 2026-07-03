package creditcard;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class ModernButton extends JButton {

    public ModernButton(String text) {
        super(text);

        // Style the button
        setBackground(new Color(129, 199, 132));  // Soft green
        setForeground(Color.BLACK);
        setFont(new Font("Arial", Font.BOLD, 14));
        setFocusPainted(false);
        setBorder(BorderFactory.createLineBorder(new Color(129, 199, 132), 2, true));

        // Add hover effects
        addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                setBackground(new Color(102, 155, 105)); // darker green on hover
            }

            public void mouseExited(MouseEvent e) {
                setBackground(new Color(129, 199, 132)); // reset to original color
            }
        });
    }
}