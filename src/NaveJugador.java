public class NaveJugador extends EntidadJuego {
    private int lives;
    private int score;

    public NaveJugador(int id, double x, double y) {
        super(id, x, y, 2, 1);
        this.lives = 3;
        this.score = 0;
    }

    public int getLives() { return lives; }
    public int getScore() { return score; }
    public void addScore(int v) { score += v; }
    public void loseLife() { lives = Math.max(0, lives - 1); }

    @Override
    public void update(MotorJuego motor) {
        // Player movement is driven by inputs; here we just clamp inside bounds
        if (x < 0) x = 0;
        if (x + width > motor.getWidth()) x = motor.getWidth() - width;
    }

    public Proyectil shoot(int nextId) {
        Proyectil p = new Proyectil(nextId, x + width/2 - 0.1, y - 1, -1, true);
        return p;
    }
}
