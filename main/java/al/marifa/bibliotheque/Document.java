package al.marifa.bibliotheque;

public class Document {
    private String code;
    private String titre;
    private boolean disponible;

    public Document(String code, String titre) {
        setCode(code);
        setTitre(titre);
        this.disponible = true;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        if (code != null && !code.trim().isEmpty()) {
            this.code = code.trim();
        } else {
            System.out.println("Erreur : le code ne doit pas être vide.");
        }
    }

    public String getTitre() {
        return titre;
    }

    public void setTitre(String titre) {
        if (titre != null && !titre.trim().isEmpty()) {
            this.titre = titre.trim();
        } else {
            System.out.println("Erreur : le titre ne doit pas être vide.");
        }
    }

    public boolean isDisponible() {
        return disponible;
    }

    protected void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public void afficherInfos() {
        String etat = disponible ? "Disponible" : "Emprunté";
        System.out.println("Code: " + code + " | Titre: " + titre + " | État: " + etat);
    }
}  