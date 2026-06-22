import java.util.Objects;

public abstract class EntidadJuego {
    protected int id;
    protected double x, y;
    protected double width, height;
    protected double vx, vy;
    protected boolean alive = true;

    public EntidadJuego(int id, double x, double y, double width, double height) {
        this.id = id;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public int getId() { return id; }
    public double getX() { return x; }
    public double getY() { return y; }
    public double getWidth() { return width; }
    public double getHeight() { return height; }
    public boolean isAlive() { return alive; }
    public void kill() { alive = false; }

    public abstract void update(MotorJuego motor);

    public boolean intersects(EntidadJuego other) {
        return this.x < other.x + other.width &&
               this.x + this.width > other.x &&
               this.y < other.y + other.height &&
               this.y + this.height > other.y;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "#" + id + "(" + x + "," + y + ")";
    }
}
