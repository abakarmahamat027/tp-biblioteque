package al.marifa.bibliotheque;

public class Revue extends Document {
    private int numero;
    private int annee;

    public Revue(String code, String titre, int numero, int annee) {
        super(code, titre);
        this.numero = numero;
        this.annee = annee;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public int getAnnee() {
        return annee;
    }

    public void setAnnee(int annee) {
        this.annee = annee;
    }

    public void emprunter() {
        if (isDisponible()) {
            setDisponible(false);
            System.out.println("Revue empruntée avec succès : " + getTitre());
        } else {
            System.out.println("Indisponible : la revue \"" + getTitre() + "\" est déjà empruntée.");
        }
    }

    public void rendre() {
        setDisponible(true);
        System.out.println("Revue rendue : " + getTitre() + " (maintenant disponible).");
    }

    @Override
    public void afficherInfos() {
        super.afficherInfos();
        System.out.println("   -> Type: Revue | Numéro: " + numero + " | Année: " + annee);
    }
}