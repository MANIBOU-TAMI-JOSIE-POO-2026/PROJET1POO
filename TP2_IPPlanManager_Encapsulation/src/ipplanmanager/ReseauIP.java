package ipplanmanager;

public class ReseauIP {

    private String adresseReseau;
    private int masqueCidr;
    private String description;

    // Constructeur
    public ReseauIP(
            String adresseReseau,
            int masqueCidr,
            String description) {

        setAdresseReseau(adresseReseau);
        setMasqueCidr(masqueCidr);
        setDescription(description);
    }

    // Getter adresse réseau
    public String getAdresseReseau() {
        return adresseReseau;
    }

    // Setter adresse réseau
    public void setAdresseReseau(String adresseReseau) {

        if (adresseReseau == null || adresseReseau.isEmpty()) {

            System.out.println("Adresse réseau invalide.");
            this.adresseReseau = "0.0.0.0";

        } else {

            this.adresseReseau = adresseReseau;
        }
    }

    // Getter masque
    public int getMasqueCidr() {
        return masqueCidr;
    }

    // Setter masque
    public void setMasqueCidr(int masqueCidr) {

        if (masqueCidr < 0 || masqueCidr > 32) {

            System.out.println("Masque CIDR invalide.");
            this.masqueCidr = 24;

        } else {

            this.masqueCidr = masqueCidr;
        }
    }

    // Getter description
    public String getDescription() {
        return description;
    }

    // Setter description
    public void setDescription(String description) {

        if (description == null || description.isEmpty()) {

            this.description = "Aucune description";

        } else {

            this.description = description;
        }
    }

    // Affichage
    public void afficher() {

        System.out.println("Réseau : "
                + adresseReseau
                + "/"
                + masqueCidr);

        System.out.println("Description : "
                + description);
    }
}