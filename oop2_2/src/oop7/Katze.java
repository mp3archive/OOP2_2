package oop7;

public class Katze extends Tier {
    private String lieblingsSpielzeug;

    public Katze(String name, int alter, String lieblingsSpielzeug) {
        super(name, alter);
        this.lieblingsSpielzeug = lieblingsSpielzeug;
    }

    @Override
    public void geraeuschMachen() {
        System.out.println("Katze miaut!");
    }

    @Override
    public String toString() {
        return super.toString() + ", Lieblingsspielzeug: " + lieblingsSpielzeug;
    }

    // Getter und Setter
    public String getLieblingsSpielzeug() {
        return lieblingsSpielzeug;
    }

    public void setLieblingsSpielzeug(String lieblingsSpielzeug) {
        this.lieblingsSpielzeug = lieblingsSpielzeug;
    }
}