          import java.awt.Rectangle;

public class Slot {
    private Rectangle rectangle;
    private Card card;

    public Slot(Rectangle r, Card c) {
        this.rectangle = r;
        this.card = c;
    }

    public Rectangle getRectangle() {
        return this.rectangle;
    }

    public void setRectangle(Rectangle r) {
        this.rectangle = r;
    }

    public Card getCard() {
        return this.card;
    }

    public void setCard(Card c) {
        this.card = c;
    }


}
