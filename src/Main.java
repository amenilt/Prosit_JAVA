package main;

import model.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Zoo myZoo = new Zoo("ZooTunis", "Tunis");

        String continuer;
        do {
            System.out.print("Nom de l'animal : ");
            String nom = sc.nextLine();

            System.out.print("Famille : ");
            String famille = sc.nextLine();

            System.out.print("Âge : ");
            int age = sc.nextInt();

            System.out.print("Est-ce un mammifère (true/false) : ");
            boolean isMammal = sc.nextBoolean();
            sc.nextLine();

            System.out.print("Type d'animal (Aquatic/Terrestrial) : ");
            String type = sc.nextLine();

            Animal a;

            if (type.equalsIgnoreCase("Aquatic")) {
                System.out.print("Habitat : ");
                String habitat = sc.nextLine();

                System.out.print("Sous-type (Dolphin/Penguin/Autre) : ");
                String subType = sc.nextLine();

                if(subType.equalsIgnoreCase("Dolphin")) {
                    System.out.print("Vitesse de nage : ");
                    float speed = sc.nextFloat();
                    sc.nextLine();
                    a = new Dolphin(famille, nom, age, isMammal, habitat, speed);
                } else if(subType.equalsIgnoreCase("Penguin")) {
                    System.out.print("Profondeur de nage : ");
                    float depth = sc.nextFloat();
                    sc.nextLine();
                    a = new Penguin(famille, nom, age, isMammal, habitat, depth);
                } else {
                    a = new Aquatic(famille, nom, age, isMammal, habitat) {
                        @Override
                        public void swim() {
                            System.out.println(name + " nage calmement dans " + habitat + ".");
                        }
                    };
                }

                ((Aquatic) a).swim();

            } else {
                System.out.print("Nombre de pattes : ");
                int legs = sc.nextInt();
                sc.nextLine();
                a = new Terrestrial(famille, nom, age, isMammal, legs);
            }

            myZoo.addAnimal(a);

            System.out.print("Voulez-vous ajouter un autre animal ? (oui/non) : ");
            continuer = sc.nextLine();

        } while (continuer.equalsIgnoreCase("oui"));

        System.out.println("\n=== Informations du Zoo ===");
        myZoo.displayZoo();
        myZoo.displayAnimals();

        System.out.println("\n=== Nage des animaux aquatiques ===");
        myZoo.makeAquaticsSwim();

        System.out.println("\n=== Statistiques ===");
        myZoo.countAquaticTypes();
        System.out.println("Profondeur maximale des pingouins : " + myZoo.maxPenguinDepth() + " m");

        sc.close();
    }
}
