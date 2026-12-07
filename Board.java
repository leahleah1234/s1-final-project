import java.awt.Rectangle;
import javax.swing.JPanel;
import java.awt.event.*;

import java.awt.Graphics;
import java.awt.Graphics2D;

public class Board extends JPanel implements MouseListener {
    private Rectangle[] rects = new Rectangle[16];

    public Board() {
        for (int i = 0; i < 16; i++) {
            int row = i / 4;
            int col = i % 4;

            rects[i] = new Rectangle(
                100 + col * 160,
                25 + row * 160,
                150, 150
            );
        }   
        
        addMouseListener(this);
    }

    @Override 
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        for (int i = 0; i < 16; i++) {
            g2d.fill(rects[i]);
        }        
    }

   public void mouseClicked(MouseEvent e) {
        
        System.out.println("clicked!!!");

        Rectangle rect = null;

        for (int i = 0; i < rects.length; i++) {
            if (rects[i].contains(e.getX(), e.getY())) {
                System.out.println("Clicked rectangle " + i);
                rect = rects[i];
                break;
            }
        }        

        if (rect != null) {
            System.out.println(rect.x);
        }
        
   }

   public void mousePressed(MouseEvent var1) {

   }

   public void mouseReleased(MouseEvent var1) {

   }

   public void mouseEntered(MouseEvent var1) {

   }

   public void mouseExited(MouseEvent var1) {

   } 


}
