// import java.util.Random;
import java.awt.*;
// import javax.swing.*;
// import java.awt.event.*;
import java.util.ArrayList;


public class Tiles {

    private int y;
    private int x; 
    private Color color; 
    
    
    ArrayList<Color> colors = new ArrayList<Color>(); 
    ArrayList<Color> usedColors = new ArrayList<Color>(); 
    


    public void paintComponent(Graphics g) {
    Graphics2D g2d = (Graphics2D) g;
    g2d.setStroke(new BasicStroke(10.0f)); 
    g.setColor(color);
    g.fillRect(x, y, 150, 150);
    }

   // public void makeTiles() {
   //    int tilesNeeded = 16;
   //    int count = 0; 
   //    while (count < tilesNeeded) {

   //       color.add(Colors);
   //       count++;

   //    }
   // }



        
        // //column 1 
        // g.fillRect(100, 25, 150, 150);
        // g.fillRect(100, 235, 150, 150);
        // g.fillRect(100, 445, 150, 150);
        // g.fillRect(100, 655, 150, 150);

        // //column 2
        // g.fillRect(400, 25, 150, 150);
        // g.fillRect(400, 235, 150, 150);
        // g.fillRect(400, 445, 150, 150);
        // g.fillRect(400, 655, 150, 150);

        // //column 3 
        // g.fillRect(700, 25, 150, 150);
        // g.fillRect(700, 235, 150, 150);
        // g.fillRect(700, 445, 150, 150);
        // g.fillRect(700, 655, 150, 150);

        // //column 4 
        // g.fillRect(1000, 25, 150, 150);
        // g.fillRect(1000, 235, 150, 150);
        // g.fillRect(1000, 445, 150, 150);
        // g.fillRect(1000, 655, 150, 150);
        // }




}
