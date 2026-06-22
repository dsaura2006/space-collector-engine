public class Proyectil extends EntidadJuego {
    private boolean fromPlayer;

    public Proyectil(int id, double x, double y, double vy, boolean fromPlayer) {
        super(id, x, y, 0.2, 0.5);
        this.vy = vy; // negative = up, positive = down
        this.fromPlayer = fromPlayer;
    }

    public boolean isFromPlayer() { return fromPlayer; }

    @Override
    public void update(MotorJuego motor) {
        y += vy;
        // mark dead if out of bounds
        if (y < 0 || y > motor.getHeight()) alive = false;
    }
}
