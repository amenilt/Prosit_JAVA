package model;

public abstract class Aquatic extends Animal {
    protected String habitat;

    public Aquatic(String family, String name, int age, boolean isMammal, String habitat) {
        super(family, name, age, isMammal);
        this.habitat = habitat;
    }

    // ✅ Instruction 26 : méthode abstraite obligatoire
    public abstract void swim();

    // ✅ Instruction 31 : redéfinition de equals()
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Aquatic)) return false;
        Aquatic other = (Aquatic) obj;
        return this.name.equalsIgnoreCase(other.name)
                && this.age == other.age
                && this.habitat.equalsIgnoreCase(other.habitat);
    }

    @Override
    public String toString() {
        return super.toString() + ", habitat='" + habitat + '\'';
    }
}
