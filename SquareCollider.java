
public class SquareCollider extends RectangleCollider {

    public SquareCollider(int x, int y, int sirina) {
        super(x, y, sirina, sirina);
    }

    @Override
    public String toString() {
        return "Square " + getWidth() + "x" + getHeight();
    }
}
