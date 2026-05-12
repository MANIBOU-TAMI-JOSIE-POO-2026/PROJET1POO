package ipplanmanager;

public class AdresseIP {

    // Attribut privé
    private String valeur;

    // Constructeur
    public AdresseIP(String valeur) {
        setValeur(valeur);
    }

    // Getter
    public String getValeur() {
        return valeur;
    }

    // Setter avec validation
    public void setValeur(String valeur) {

        if (valeur == null || valeur.isEmpty()) {

            System.out.println("Erreur : adresse IP invalide.");
            this.valeur = "0.0.0.0";

        } else {

            this.valeur = valeur;
        }
    }

    // Méthode supplémentaire demandée
    public boolean estAdresseLocale() {

        return valeur.startsWith("192.");
    }

    // Affichage
    public void afficher() {

        System.out.println("Adresse IP : " + valeur);
    }
}