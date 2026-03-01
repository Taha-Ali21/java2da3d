package TahaAli.Cheema.joc3d;  // MAKE SURE THIS MATCHES YOUR PACKAGE NAME!

public class FaseJoc {

    public static void main(String[] args) {
        // Create game events - NOW WITH DEPTH PARAMETER (last number)
        // Format: EventJoc("name", seconds, width, height, depth)
        EventJoc eventJoc1 = new EventJoc("mina", 10, 800, 600, 800);
        EventJoc eventJoc2 = new EventJoc("cactus", 5, 800, 600, 800);
        EventJoc eventJoc3 = new EventJoc("sotrac", 7, 400, 400, 400);
        EventJoc eventJoc4 = new EventJoc("lo clot", null, 800, 600, 800); // null = infinite
        EventJoc eventJoc5 = new EventJoc("columna", 11, 800, 600, 800);

        // Create threads for each event
        Thread t1 = new Thread(eventJoc1);
        Thread t2 = new Thread(eventJoc2);
        Thread t3 = new Thread(eventJoc3);
        Thread t4 = new Thread(eventJoc4);
        Thread t5 = new Thread(eventJoc5);

        // Start all threads
        System.out.println("INICI - Game Started");
        System.out.println("3D Mode Activated - Showing X, Y, Z positions");
        System.out.println("----------------------------------------");

        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t5.start();

        System.out.println("FINAL - All threads launched");
        System.out.println("(Events will continue running in background)");
    }
}