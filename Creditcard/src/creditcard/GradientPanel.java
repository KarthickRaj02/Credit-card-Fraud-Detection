package creditcard;

import javax.swing.*;
import java.awt.*;
import java.net.URL;

public class GradientPanel extends JPanel {

    private Image backgroundImage;

    public GradientPanel() {
        // Load the background image (change path as necessary)
        URL url = getClass().getResource("/path/to/your/background.jpg"); // Correct path to your image
        if (url != null) {
            backgroundImage = new ImageIcon(url).getImage(); // Load image if available
        } else {
            backgroundImage = null;  // Set to null if image is not found
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int w = getWidth();
        int h = getHeight();

        // If backgroundImage is not null, use the image as background
        if (backgroundImage != null) {
            g2d.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);
        } else {
            // Fallback to a solid color if the image is not available
            g2d.setColor(new Color(240, 248, 255)); // Light cyan color
            g2d.fillRect(0, 0, w, h);  // Fill the background with the color
        }

        // Optional: Gradient overlay (can be adjusted as per your design)
        Color c1 = new Color(240, 248, 255); // Light cyan
        Color c2 = new Color(187, 222, 251); // Light blue
        GradientPaint gradient = new GradientPaint(0, 0, c1, w, h, c2);
        g2d.setPaint(gradient);
        g2d.fillRect(0, 0, w, h);
    }
}