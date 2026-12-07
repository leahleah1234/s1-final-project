import java.util.Random;
// import java.awt.*;
// import javax.swing.*;
// import java.awt.event.*;
// import java.util.ArrayList;

import javax.swing.JFrame;



public class MemoryGame {

    Random rand = new Random(); 
    Board board;
    private JFrame frame;

    public MemoryGame() {
        // JFrame myFrame = new JFrame();
        // myFrame.setSize(1500, 1000);
        // myFrame.add(this);
        // myFrame.setVisible(true);

        // addMouseListener(this);
        board = new Board();
        frame = new JFrame("Memory Game");

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1500, 1000);        

        frame.add(board);

        frame.setVisible(true);
    }

    // @Override
    // public void paintComponent(Graphics g) {
    //     // Graphics2D g2d = (Graphics2D) g;
    //     // g2d.setStroke(new BasicStroke(10.0f)); 

    //     // //column 1 
    //     // g.fillRect(100, 25, 150, 150);
    //     // g.fillRect(100, 235, 150, 150);
    //     // g.fillRect(100, 445, 150, 150);
    //     // g.fillRect(100, 655, 150, 150);

    //     // //column 2
    //     // g.fillRect(400, 25, 150, 150);
    //     // g.fillRect(400, 235, 150, 150);
    //     // g.fillRect(400, 445, 150, 150);
    //     // g.fillRect(400, 655, 150, 150);

    //     // //column 3 
    //     // g.fillRect(700, 25, 150, 150);
    //     // g.fillRect(700, 235, 150, 150);
    //     // g.fillRect(700, 445, 150, 150);
    //     // g.fillRect(700, 655, 150, 150);

    //     // //column 4 
    //     // g.fillRect(1000, 25, 150, 150);
    //     // g.fillRect(1000, 235, 150, 150);
    //     // g.fillRect(1000, 445, 150, 150);
    //     // g.fillRect(1000, 655, 150, 150);
    // }

    // public void setColors() {
    //     rand.nextInt()
    // }





}
