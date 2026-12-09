import java.util.Random;
import javax.swing.JFrame;

public class MemoryGame {

    Random rand = new Random(); 
    Board board;
    private JFrame frame;

    public MemoryGame() {

        board = new Board();
        frame = new JFrame("Memory Game");

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(1500, 1000);        

        frame.add(board);

        frame.setVisible(true);
    }
}
