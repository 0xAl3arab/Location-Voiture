import java.util.Date;

public class TestAgence {
    public static void main(String[] args) {

        // • Créer une agence nommée « BerrechidVoiture »
        Agence agence = new Agence("BerrechidVoiture");

        // • Ajouter 2 Clients
        Client c1 = new Client("Omar", "0600000000", "omar@mail.com");
        Client c2 = new Client("Karim", "0611111111", "karim@mail.com");
        agence.addClient(c1);
        agence.addClient(c2);

        // • Ajouter 3 voitures (BMW & AUDI uniquement)
        Voiture v1 = new Voiture("A11", "AUDI", 400);
        Voiture v2 = new Voiture("B33", "BMW", 500);
        Voiture v3 = new Voiture("A22", "AUDI", 450);
        agence.addVoiture(v1);
        agence.addVoiture(v2);
        agence.addVoiture(v3);

        // • Affichage des voitures de marque AUDI
        System.out.println("\n=== Les voitures AUDI disponibles ===");
        Voiture[] listAudi = agence.getListVoitureByMarq("AUDI");
        for (Voiture v : listAudi) {
            if (v != null)
                System.out.println(v);
        }

        // • Location d’une voiture AUDI par le premier client
        System.out.println("\n=== Location voiture AUDI par le Client 1 ===");
        agence.addLocation(1, "A11", new Date());
        System.out.println("Location effectuée !");

        // • Retour de la voiture et fin de location
        System.out.println("\n=== Retour de la voiture ===");
        agence.deleteLocation(1, "A11");
        System.out.println("Retour effectué et location terminée !");

        System.out.println("\n=== Etat de l'agence ===");
        System.out.println(agence);
    }
}
