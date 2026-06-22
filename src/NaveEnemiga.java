public class NaveEnemiga extends EntidadJuego {
    private double leftBound, rightBound;

    public NaveEnemiga(int id, double x, double y, double leftBound, double rightBound) {
        super(id, x, y, 2, 1);
        this.leftBound = leftBound;
        this.rightBound = rightBound;
        this.vx = 0.5; // patrol speed
    }

    @Override
    public void update(MotorJuego motor) {
        x += vx;
        if (x < leftBound) { x = leftBound; vx = -vx; }
        if (x + width > rightBound) { x = rightBound - width; vx = -vx; }
        // chance to drop a projectile (omitted randomness for determinism)
    }
}
