package main;

import model.Zoo;
import model.Animal;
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
            sc.nextLine(); // consommer le retour chariot

            Animal a = new Animal(famille, nom, age, isMammal);
            myZoo.addAnimal(a);

            System.out.print("Voulez-vous ajouter un autre animal ? (oui/non) : ");
            continuer = sc.nextLine();
        } while (continuer.equalsIgnoreCase("oui"));

        myZoo.displayZoo();
        myZoo.displayAnimals();
    }
}



