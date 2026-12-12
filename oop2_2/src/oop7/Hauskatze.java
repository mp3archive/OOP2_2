package oop7;

public class Hauskatze extends Katze {
    private boolean wohnungskatze;

    public Hauskatze(String name, int alter, String lieblingsSpielzeug, boolean wohnungskatze) {
        super(name, alter, lieblingsSpielzeug);
        this.wohnungskatze = wohnungskatze;
    }

    @Override
    public void schlafen() {
        System.out.println("Katze schläft gemütlich auf dem Sofa.");
    }

    @Override
    public String toString() {
        return super.toString() + ", Wohnungskatze: " + wohnungskatze;
    }

    // Getter und Setter
    public boolean isWohnungskatze() {
        return wohnungskatze;
    }

    public void setWohnungskatze(boolean wohnungskatze) {
        this.wohnungskatze = wohnungskatze;
    }
}