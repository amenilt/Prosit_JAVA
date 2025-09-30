import java.util.Scanner;  // ← obligatoire pour Scanner


public class ZooManagement {
    // Variables membres
    int nbrCages;
    String zooName;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ZooManagement zoo = new ZooManagement();

        // Saisie du nom du zoo
        while (true) {
            System.out.print("Entrez le nom du zoo : ");
            zoo.zooName = sc.nextLine().trim();
            if (!zoo.zooName.isEmpty()) {
                break;
            }
            System.out.println("Le nom ne peut pas être vide. Réessayez.");
        }

        // Saisie du nombre de cages
        while (true) {
            System.out.print("Entrez le nombre de cages : ");
            if (sc.hasNextInt()) {
                zoo.nbrCages = sc.nextInt();
                if (zoo.nbrCages > 0) {
                    break;
                } else {
                    System.out.println("Le nombre de cages doit être positif.");
                }
            } else {
                System.out.println("Veuillez entrer un entier valide.");
                sc.next(); // vider l’entrée invalide
            }
        }

        // Affichage final
        System.out.println("Le zoo s'appelle " + zoo.zooName + " et contient " + zoo.nbrCages + " cages.");
        sc.close();
    }
}


