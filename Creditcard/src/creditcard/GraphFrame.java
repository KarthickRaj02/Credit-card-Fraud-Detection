package creditcard;

import javax.swing.*;
import java.awt.*;

public class GraphFrame extends JFrame {

    public GraphFrame() {

        setTitle("Graph");
        setSize(400,300);

        setVisible(true);
    }

    public void paint(Graphics g){

        g.setColor(Color.BLUE);
        g.fillRect(100,150,50,100);

        g.setColor(Color.RED);
        g.fillRect(200,100,50,150);

        g.setColor(Color.BLACK);
        g.drawString("Accuracy Graph",150,50);
    }
}