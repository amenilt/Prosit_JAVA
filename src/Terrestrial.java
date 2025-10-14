package model;

public class Terrestrial extends Animal {
    private int legsNumber;

    public Terrestrial(String family, String name, int age, boolean isMammal, int legsNumber) {
        super(family, name, age, isMammal);
        this.legsNumber = legsNumber;
    }

    @Override
    public String toString() {
        return super.toString() + ", legsNumber=" + legsNumber;
    }
}
