package TahaAli.Cheema.joc3d;  // MAKE SURE THIS MATCHES YOUR PACKAGE NAME!

import java.util.Random;

public class EventJoc implements Runnable {

    @Override
    public void run() {
        aparicions();
    }

    // Properties (variables)
    private String nomEvent;
    private Integer maximSegonsEnPantalla;
    private int maxAmplePantalla;
    private int maxAlturaPantalla;
    private int midaProfunditatPantalla;

    // Constructor - UPDATED to include depth
    public EventJoc(String nomEvent, Integer maximSegonsEnPantalla,
                    int maxAmplePantalla, int maxAlturaPantalla,
                    int midaProfunditatPantalla) {
        this.nomEvent = nomEvent;
        this.maximSegonsEnPantalla = maximSegonsEnPantalla;
        this.maxAmplePantalla = maxAmplePantalla;
        this.maxAlturaPantalla = maxAlturaPantalla;
        this.midaProfunditatPantalla = midaProfunditatPantalla; // NEW
    }

    // Main game logic - UPDATED for 3D
    public void aparicions() {
        int segonsEnPantallaActuals = 0;
        int x = 0;
        int y = 0;
        int z = 0;

        while (maximSegonsEnPantalla == null || segonsEnPantallaActuals <= maximSegonsEnPantalla) {

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.err.println(e.getMessage());
            }

            // Generate random positions
            x = getPosicio(maxAmplePantalla, (maxAmplePantalla) * -1);
            y = getPosicio(maxAlturaPantalla, (maxAlturaPantalla) * -1);
            z = getPosicio(midaProfunditatPantalla, (midaProfunditatPantalla) * -1); // NEW: Random Z

            // Print the position - NOW WITH Z!
            System.out.println(nomEvent + " X:" + x + " Y:" + y + " Z:" + z);

            segonsEnPantallaActuals++;
        }
    }

    // Helper method to generate random position
    private int getPosicio(int max, int min) {
        Random r = new Random();
        return r.nextInt(max - min + 1) + min;
    }
}