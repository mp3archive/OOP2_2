package oop7;

public class Hund extends Tier {
    private boolean geimpft;

    public Hund(String name, int alter, boolean geimpft) {
        super(name, alter);
        this.geimpft = geimpft;
    }

    @Override
    public void geraeuschMachen() {
        System.out.println("Hund bellt!");
    }

    @Override
    public String toString() {
        return super.toString() + ", Geimpft: " + geimpft;
    }

    // Getter und Setter
    public boolean isGeimpft() {
        return geimpft;
    }

    public void setGeimpft(boolean geimpft) {
        this.geimpft = geimpft;
    }
}