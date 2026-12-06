package al.marifa.bibliotheque;

public class Livre extends Document {
    private String auteur;
    private int nbPages;

    public Livre(String code, String titre, String auteur, int nbPages) {
        super(code, titre);
        this.auteur = auteur;
        this.nbPages = nbPages;
    }

    public String getAuteur() {
        return auteur;
    }

    public void setAuteur(String auteur) {
        this.auteur = auteur;
    }

    public int getNbPages() {
        return nbPages;
    }

    public void setNbPages(int nbPages) {
        this.nbPages = nbPages;
    }

    public void emprunter() {
        if (isDisponible()) {
            setDisponible(false);
            System.out.println("Livre emprunté avec succès : " + getTitre());
        } else {
            System.out.println("Indisponible : le livre \"" + getTitre() + "\" est déjà emprunté.");
        }
    }

    public void rendre() {
        setDisponible(true);
        System.out.println("Livre rendu : " + getTitre() + " (maintenant disponible).");
    }

    @Override
    public void afficherInfos() {
        super.afficherInfos();
        System.out.println("   -> Type: Livre | Auteur: " + auteur + " | Pages: " + nbPages);
    }
}