public class Main {
    public static void main(String[] args) {
        MotorJuego motor = new MotorJuego();
        NaveJugador jugador = new NaveJugador(0, 20, 22);
        motor.setJugador(jugador);

        // spawn a few enemies
        motor.spawnEnemigo(5, 2);
        motor.spawnEnemigo(15, 2);
        motor.spawnEnemigo(25, 4);

        motor.start();

        // simulate a few ticks with inputs
        for (int t = 0; t < 20; t++) {
            if (t == 2) motor.pulsarAccion();
            if (t == 4) motor.moverJugador("derecha");
            if (t == 6) motor.pulsarAccion();
            if (t == 10) System.out.println(motor.quickSave());
            motor.update();
        }

        System.out.println("[Main] Fin simulación. Puntos: " + jugador.getScore() + ", Vidas: " + jugador.getLives());
    }
}
