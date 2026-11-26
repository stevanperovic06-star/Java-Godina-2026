public class RectangleCollider implements Collidable {
    private int x;
    private int y;
    private int width;
    private int height;

    public RectangleCollider(int x, int y, int width, int height) {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Širina i visina kolajdera moraju biti veće od nule");
        }
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

   
    @Override
    public boolean intersects(Collidable other) {
        if (!(other instanceof RectangleCollider)) {
            return false;
        }
        RectangleCollider r = (RectangleCollider) other;
        return x < r.x + r.width
                && x + width > r.x
                && y < r.y + r.height
                && y + height > r.y;
    }

    @Override
    public String toString() {
        return "Rectangle " + width + "x" + height;
    }
}
