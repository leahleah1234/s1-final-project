import java.util.Random;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.util.ArrayList;


public class Simon extends JPanel implements MouseListener {

    Random rand = new Random(); 
 

    public Simon() {
        JFrame myFrame = new JFrame();
        myFrame.setSize(1500, 1000);
        myFrame.add(this);
        myFrame.setVisible(true);

        addMouseListener(this);
    }

        public void paintComponent(Graphics g) {
        Graphics2D g2d = (Graphics2D) g;
        g2d.setStroke(new BasicStroke(10.0f)); 

        g.fillRect(100, 25, 150, 150);
        g.fillRect(100, 235, 150, 150);
        g.fillRect(100, 445, 150, 150);
        g.fillRect(100, 655, 150, 150);
    }

    public void setColors() {
        rand.nextInt()
    }





}
