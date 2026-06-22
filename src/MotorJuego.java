import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class MotorJuego {
    public enum Estado { READY, RUNNING, PAUSED, GAME_OVER }

    private int width = 40;
    private int height = 25;
    private Estado estado = Estado.READY;
    private List<EntidadJuego> entidades = new ArrayList<>();
    private NaveJugador jugador;
    private int nextId = 1;

    public MotorJuego() {}

    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public Estado getEstado() { return estado; }

    public void start() {
        if (estado == Estado.RUNNING) return;
        estado = Estado.RUNNING;
        System.out.println("[Motor] Partida iniciada");
    }
    public void pause() { if (estado == Estado.RUNNING) { estado = Estado.PAUSED; System.out.println("[Motor] Pausado"); } }
    public void resume() { if (estado == Estado.PAUSED) { estado = Estado.RUNNING; System.out.println("[Motor] Reanudado"); } }
    public void gameOver() { estado = Estado.GAME_OVER; System.out.println("[Motor] GAME OVER"); }

    public void setJugador(NaveJugador j) { this.jugador = j; addEntidad(j); }

    public void addEntidad(EntidadJuego e) { entidades.add(e); }

    public void spawnEnemigo(double x, double y) {
        NaveEnemiga e = new NaveEnemiga(nextId++, x, y, 0, width);
        addEntidad(e);
        System.out.println("[Motor] Enemigo spawn: " + e);
    }

    public void update() {
        if (estado != Estado.RUNNING) return;
        System.out.println("[Motor] Tick - entidades=" + entidades.size());

        // update all
        for (EntidadJuego e : entidades) e.update(this);

        // collisions
        checkCollisions();

        // remove dead
        Iterator<EntidadJuego> it = entidades.iterator();
        while (it.hasNext()) {
            EntidadJuego e = it.next();
            if (!e.isAlive()) {
                System.out.println("[Motor] Eliminar: " + e);
                it.remove();
            }
        }

        // check game over
        if (jugador != null && jugador.getLives() <= 0) {
            gameOver();
        }
    }

    private void checkCollisions() {
        List<EntidadJuego> ents = new ArrayList<>(entidades);
        for (EntidadJuego a : ents) {
            for (EntidadJuego b : ents) {
                if (a == b) continue;
                if (!a.isAlive() || !b.isAlive()) continue;
                if (a.intersects(b)) {
                    handleCollision(a, b);
                }
            }
        }
    }

    private void handleCollision(EntidadJuego a, EntidadJuego b) {
        // projectile vs enemy
        if (a instanceof Proyectil && b instanceof NaveEnemiga) {
            Proyectil p = (Proyectil)a; NaveEnemiga ne = (NaveEnemiga)b;
            if (p.isFromPlayer()) {
                ne.kill(); p.kill();
                if (jugador != null) jugador.addScore(100);
                System.out.println("[Motor] Proyectil impacta enemigo -> +100 pts");
            }
        }
        if (b instanceof Proyectil && a instanceof NaveEnemiga) {
            handleCollision(b, a); return;
        }

        // enemy hits player
        if (a instanceof NaveEnemiga && b instanceof NaveJugador) {
            NaveJugador pj = (NaveJugador)b; NaveEnemiga ne = (NaveEnemiga)a;
            ne.kill(); pj.loseLife();
            System.out.println("[Motor] Enemigo colisiona con jugador -> vida -1");
        }
        if (b instanceof NaveEnemiga && a instanceof NaveJugador) {
            handleCollision(b, a); return;
        }
    }

    public void moverJugador(String direccion) {
        if (jugador == null) return;
        switch (direccion.toLowerCase()) {
            case "izquierda": jugador.x -= 1; break;
            case "derecha": jugador.x += 1; break;
        }
        System.out.println("[Input] Mover jugador: " + direccion + " -> " + jugador);
    }

    public void pulsarAccion() {
        if (jugador == null) return;
        Proyectil p = jugador.shoot(nextId++);
        addEntidad(p);
        System.out.println("[Input] Jugador dispara: " + p);
    }

    public String quickSave() {
        StringBuilder sb = new StringBuilder();
        sb.append("{\n");
        sb.append("  \"estado\": \"").append(estado).append("\",\n");
        if (jugador != null) {
            sb.append("  \"jugador\": { \"x\": ").append(jugador.getX()).append(", \"y\": ").append(jugador.getY()).append(", \"vidas\": ").append(jugador.getLives()).append(", \"puntos\": ").append(jugador.getScore()).append(" },\n");
        }
        sb.append("  \"entidades\": [\n");
        for (EntidadJuego e : entidades) {
            sb.append("    { \"tipo\": \"").append(e.getClass().getSimpleName()).append("\", \"id\": ").append(e.getId()).append(", \"x\": ").append(e.getX()).append(", \"y\": ").append(e.getY()).append(" },\n");
        }
        sb.append("  ]\n}");
        return sb.toString();
    }
}
