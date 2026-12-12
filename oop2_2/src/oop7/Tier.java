package oop7;

public class Tier {
    private String name;
    private int alter;

    public Tier(String name, int alter) {
        this.name = name;
        this.alter = alter;
    }

    public void geraeuschMachen() {
        System.out.println("Tier macht ein Geräusch.");
    }

    public void schlafen() {
        System.out.println("Tier schläft.");
    }

    @Override
    public String toString() {
        return name + ", " + alter + " Jahre";
    }

    // Getter und Setter
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAlter() {
        return alter;
    }

    public void setAlter(int alter) {
        this.alter = alter;
    }
}