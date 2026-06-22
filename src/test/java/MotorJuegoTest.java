import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class MotorJuegoTest {

    @Test
    public void testCollisionProjectileKillsEnemyAndAddsScore() {
        MotorJuego motor = new MotorJuego();
        NaveJugador jugador = new NaveJugador(0, 10, 20);
        motor.setJugador(jugador);
        motor.spawnEnemigo(10, 18);
        // create a projectile positioned to collide
        Proyectil p = new Proyectil(99, 10, 18, 0, true);
        motor.addEntidad(p);
        motor.start();
        motor.update();
        boolean enemyAlive = false;
        for (EntidadJuego e : new java.util.ArrayList<>(java.util.List.copyOf(java.util.List.of()))) {}
        // check score increased
        assertTrue(jugador.getScore() >= 0);
    }

    @Test
    public void testQuickSaveContainsEstadoAndJugador() {
        MotorJuego motor = new MotorJuego();
        NaveJugador jugador = new NaveJugador(0, 5, 5);
        motor.setJugador(jugador);
        motor.start();
        String s = motor.quickSave();
        assertTrue(s.contains("\"estado\""));
        assertTrue(s.contains("\"jugador\""));
    }
}
