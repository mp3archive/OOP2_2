package oop7;

public class TierTest {
    public static void main(String[] args) {

        Tier hund = new Hund("Hund", 5, true);
        Tier katze = new Katze("Katze", 3, "Maus");
        Tier hauskatze = new Hauskatze("Hauskatze", 4, "Laserpointer", true);

        System.out.println("toString()");
        System.out.println(hund);
        System.out.println(katze);
        System.out.println(hauskatze);

        System.out.println();

        System.out.println("Geräusche und Schlafverhalten");

        System.out.print("Hund: ");
        hund.geraeuschMachen();
        hund.schlafen();

        System.out.print("\nKatze: ");
        katze.geraeuschMachen();
        katze.schlafen();

        System.out.print("\nHauskatze: ");
        hauskatze.geraeuschMachen();
        hauskatze.schlafen();
    }
}