public class Ball {
    private float x;
    private float y;
    private int radius;
    private float xDelta;
    private float yDelta;

    public Ball(float x, float y, int radius, float deltaX, float deltaY) {
        this.x = x;
        this.y = y;
        this.radius = radius;
        this.xDelta = deltaX;
        this.yDelta = deltaY;
    }
    public float getX() {
        return x;
    }
    public void setX(float x) {
        this.x = x;
    }
    public float getY() {
        return y;
    }
    public void setY(float y) {
        this.y = y;
    }
    public int getRadius() {
        return radius;
    }
    public void setRadius(int radius) {
        this.radius = radius;
    }
    public float getXDelta() {
        return xDelta;
    }
    public void setXDelta(float xDelta) {
        this.xDelta = xDelta;
    }
    public float getYDelta() {
        return yDelta;
    }
    public void setYDelta(float yDelta) {
        this.yDelta = yDelta;
    }
    public void move() {
        x += xDelta;
        y += yDelta;
    }
    public void reflectHorizontal() {
        yDelta = -yDelta;
    }
    public void reflectVertical() {
        xDelta = -xDelta;
    }

    @Override
    public String toString() {
        return String.format("Ball[(%.1f, %.1f), speed=(%.1f, %.1f)]", x, y, xDelta, yDelta);
    }
}
