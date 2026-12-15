import java.awt.Rectangle;
import javax.swing.JPanel;
import java.awt.event.*;
import java.util.ArrayList;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Color;
import java.util.Random;
import java.util.Comparator;
import javax.swing.Timer;
import java.awt.Font;

public class Board extends JPanel implements MouseListener {

    private Slot[] slots = new Slot[16];

    private Slot[] selectedSlots = new Slot[2];
    private int tries = 0;

    public Board() {

        Random rand = new Random();

        ArrayList<Card> cards = new ArrayList<Card>();

        cards.add(new Card(Color.RED, rand.nextInt(5000)));
        cards.add(new Card(Color.BLUE, rand.nextInt(5000)));
        cards.add(new Card(Color.GREEN, rand.nextInt(5000)));
        cards.add(new Card(Color.YELLOW, rand.nextInt(5000)));
        cards.add(new Card(Color.ORANGE, rand.nextInt(5000)));
        cards.add(new Card(Color.PINK, rand.nextInt(5000)));
        cards.add(new Card(Color.MAGENTA, rand.nextInt(5000)));
        cards.add(new Card(Color.CYAN, rand.nextInt(5000)));
        cards.add(new Card(Color.RED, rand.nextInt(5000)));
        cards.add(new Card(Color.BLUE, rand.nextInt(5000)));
        cards.add(new Card(Color.GREEN, rand.nextInt(5000)));
        cards.add(new Card(Color.YELLOW, rand.nextInt(5000)));
        cards.add(new Card(Color.ORANGE, rand.nextInt(5000)));
        cards.add(new Card(Color.PINK, rand.nextInt(5000)));
        cards.add(new Card(Color.MAGENTA, rand.nextInt(5000)));
        cards.add(new Card(Color.CYAN, rand.nextInt(5000)));

        for (Card c : cards) {
            System.out.println(c.getSortOrder());
        }
        System.out.println("============================");

        cards.sort(Comparator.comparingInt(Card::getSortOrder));

        for (Card c : cards) {
            System.out.printf("Card %s. Sort %d\n", c.getColor(), c.getSortOrder());
        }

        for (int i = 0; i < 16; i++) {
            int row = i / 4;
            int col = i % 4;

            Rectangle rectangle = new Rectangle(
                    100 + col * 160,
                    25 + row * 160,
                    150, 150);

            Card card = cards.get(i);

            slots[i] = new Slot(rectangle, card);
        }

        addMouseListener(this);
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;

        g.setColor(Color.BLACK);
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.drawString("Tries: " + tries, 100, 700);

        for (int i = 0; i < 16; i++) {
            Slot slot = this.slots[i];

            Rectangle rectangle = slot.getRectangle();
            Card card = slot.getCard();

            if (card == null) {
                g2d.setColor(Color.WHITE);
            } else {
                g2d.setColor(card.getColor());
            }
            g2d.fill(rectangle);
        }
    }

    public void mouseClicked(MouseEvent e) {

        System.out.println("clicked!!!");

        Slot currentSlot = this.getSelectedSlot(e.getX(), e.getY());

        if (currentSlot != null) {
            this.setSelectedSlots(currentSlot);
            repaint();
        }
    }

    private Slot getSelectedSlot(int x, int y) {        
        for (int i = 0; i < slots.length; i++) {
            Slot slot = slots[i];
            Rectangle rectangle = slot.getRectangle();

            if (rectangle.contains(x, y)) {
                System.out.println("Clicked rectangle " + i);
                return slot;
            }
        }       

        return null;
    }

    private void setSelectedSlots(Slot currentSlot) {
    
        Card card = currentSlot.getCard();
        if (card == null) {
            return;
        }
        
        card.setIsFlippedUp(true);

        if (this.selectedSlots[0] == null) {
            selectedSlots[0] = currentSlot;

        } else {
            this.tries++;
            selectedSlots[1] = currentSlot;

            Timer timer = new Timer(2000, f -> {
                evaluateBoard();
            });
            timer.setRepeats(false);
            timer.start();
        }        
    }

    public void evaluateBoard() {

        if (selectedSlots[0].getCard().getColor() == selectedSlots[1].getCard().getColor()) {
            selectedSlots[0].setCard(null);
            selectedSlots[1].setCard(null);
        } else {
            selectedSlots[0].getCard().setIsFlippedUp(false);
            selectedSlots[1].getCard().setIsFlippedUp(false);
        }

        selectedSlots[0] = null;
        selectedSlots[1] = null;
        repaint();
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
