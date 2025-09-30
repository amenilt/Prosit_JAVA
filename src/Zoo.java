package model;

public class Zoo {
    private final Animal[] animals;
    private String name;
    private String city;
    private int compteur; // nombre actuel d’animaux
    private static final int MAX_CAGES = 25;

    public Zoo(String name, String city) {
        setName(name);
        this.city = city;
        this.animals = new Animal[MAX_CAGES];
        this.compteur = 0;
    }

    public String getName() { return name; }
    public String getCity() { return city; }
    public int getCompteur() { return compteur; }

    public void setName(String name) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("Le nom du zoo ne peut pas être vide !");
        }
        this.name = name;
    }

    // Méthode pour vérifier si le zoo est plein
    public boolean isFull() {
        return compteur >= MAX_CAGES;
    }

    // Ajouter un animal avec unicité et capacité max
    public boolean addAnimal(Animal animal) {
        if (isFull()) {
            System.out.println("❌ Le zoo est plein ! Impossible d’ajouter " + animal.getName());
            return false;
        }
        for (int i = 0; i < compteur; i++) {
            if (animals[i].getName().equalsIgnoreCase(animal.getName())) {
                System.out.println("❌ L’animal " + animal.getName() + " existe déjà !");
                return false;
            }
        }
        animals[compteur] = animal;
        compteur++;
        System.out.println("✅ Animal ajouté : " + animal.getName());
        return true;
    }

    // Supprimer un animal
    public boolean removeAnimal(Animal animal) {
        for (int i = 0; i < compteur; i++) {
            if (animals[i].getName().equals(animal.getName())) {
                for (int j = i; j < compteur - 1; j++) {
                    animals[j] = animals[j + 1];
                }
                animals[compteur - 1] = null;
                compteur--;
                System.out.println("✅ Animal supprimé : " + animal.getName());
                return true;
            }
        }
        System.out.println("❌ Animal non trouvé : " + animal.getName());
        return false;
    }

    public void displayZoo() {
        System.out.println("Zoo: " + name + " | Ville: " + city + " | Nombre de cages: " + MAX_CAGES);
    }

    public void displayAnimals() {
        System.out.println("Animaux dans le zoo :");
        for (int i = 0; i < compteur; i++) {
            System.out.println(" - " + animals[i]);
        }
    }

    // Comparer deux zoos
    public static Zoo comparerZoos(Zoo z1, Zoo z2) {
        return z1.compteur >= z2.compteur ? z1 : z2;
    }
}




