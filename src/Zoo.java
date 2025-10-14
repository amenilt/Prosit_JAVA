package model;

public class Zoo {
    private String name;
    private String city;
    private Animal[] animals;
    private Aquatic[] aquaticAnimals;
    private int animalCount;
    private int aquaticCount;
    private static final int MAX_ANIMALS = 25;
    private static final int MAX_AQUATICS = 10;

    public Zoo(String name, String city) {
        this.name = name;
        this.city = city;
        this.animals = new Animal[MAX_ANIMALS];
        this.aquaticAnimals = new Aquatic[MAX_AQUATICS];
        this.animalCount = 0;
        this.aquaticCount = 0;
    }

    public void addAnimal(Animal a) {
        if (animalCount < MAX_ANIMALS) {
            animals[animalCount++] = a;
            if (a instanceof Aquatic) {
                addAquaticAnimal((Aquatic) a);
            }
        } else {
            System.out.println("Zoo plein !");
        }
    }

    // ✅ Instruction 25
    public void addAquaticAnimal(Aquatic aquatic) {
        if (aquaticCount < MAX_AQUATICS) {
            aquaticAnimals[aquaticCount++] = aquatic;
        } else {
            System.out.println("Tableau des animaux aquatiques plein !");
        }
    }

    public void displayZoo() {
        System.out.println("Zoo : " + name + " à " + city);
    }

    public void displayAnimals() {
        System.out.println("Liste des animaux du zoo :");
        for (int i = 0; i < animalCount; i++) {
            System.out.println(animals[i]);
        }
    }

    // ✅ Instruction 26
    public void makeAquaticsSwim() {
        System.out.println("\nLes animaux aquatiques nagent :");
        for (int i = 0; i < aquaticCount; i++) {
            aquaticAnimals[i].swim();
        }
    }

    // ✅ Instruction 27
    public float maxPenguinDepth() {
        float max = 0;
        for (int i = 0; i < aquaticCount; i++) {
            if (aquaticAnimals[i] instanceof Penguin) {
                float depth = ((Penguin) aquaticAnimals[i]).getSwimmingDepth();
                if (depth > max) max = depth;
            }
        }
        return max;
    }

    // ✅ Instruction 28
    public void countAquaticTypes() {
        int dolphins = 0, penguins = 0;
        for (int i = 0; i < aquaticCount; i++) {
            if (aquaticAnimals[i] instanceof Dolphin) dolphins++;
            if (aquaticAnimals[i] instanceof Penguin) penguins++;
        }
        System.out.println("\nNombre de dauphins : " + dolphins);
        System.out.println("Nombre de pingouins : " + penguins);
    }
}
