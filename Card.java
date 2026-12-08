import java.awt.*;
import java.util.ArrayList;

public class Card {

    private Color color;
    private int sortOrder;
    private boolean isFlippedUp = false;

    public Card(Color c, int s) {
        this.color = c;
        this.sortOrder = s;

    }

    public Color getColor() {
        if(this.isFlippedUp) {
            return this.color;
        }
        return Color.BLACK;
    }

    public void setColor(Color c) {
        this.color = c;
    }

    public int getSortOrder() {
        return this.sortOrder;
    }

    public void setSortOrder(int s) {
        this.sortOrder = s;
    }

    public boolean getIsFlippedUp() {
        return isFlippedUp; 
    }
    public void setIsFlippedUp(boolean f) {
        this.isFlippedUp = f;
    }

}
