package al.marifa.bibliotheque;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Document> documents = new ArrayList<>();

        Livre livre1 = new Livre("L01", "Programmation Java Avancée", "A. Diallo", 320);
        Livre livre2 = new Livre("L02", "Réseaux et Systèmes", "M. Mahamat", 245);
        Livre livre3 = new Livre("L03", "langue arab", "M.Abakar", 027);   
        Revue revue1 = new Revue("R01", "IEEE Computer", 12, 2026);

        documents.add(livre1);
        documents.add(livre2);
        documents.add(livre3);
        documents.add(revue1);

        System.out.println("=== Liste complète des documents ===");
        afficherTousDocuments(documents);

        System.out.println("\n=== Recherche par code (L02) ===");
        Document trouve = rechercherParCode(documents, "L02");
        if (trouve != null) {
            trouve.afficherInfos();
        } else {
            System.out.println("Aucun document trouvé avec ce code.");
        }

        System.out.println("\n=== Test d'emprunt et de retour sur L02 ===");
        if (trouve instanceof Livre) {
            Livre l = (Livre) trouve;
            l.emprunter();
            l.emprunter();
            l.emprunter();
            l.rendre();
        }

        System.out.println("\n=== Liste mise à jour ===");
        afficherTousDocuments(documents);
    }

    public static void afficherTousDocuments(ArrayList<Document> documents) {
        for (Document doc : documents) {
            doc.afficherInfos();
        }
    }

    public static Document rechercherParCode(ArrayList<Document> documents, String code) {
        if (code == null) {
            return null;
        }
        for (Document doc : documents) {
            if (code.trim().equalsIgnoreCase(doc.getCode())) {
                return doc;
            }
        }
        return null;
    }
}