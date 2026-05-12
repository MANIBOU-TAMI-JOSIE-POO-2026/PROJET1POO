/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ipplanmanager;

/**
 *
 * @author josie
 */
public class InterfaceReseau {
     private String nom;
    private AdresseIP adresseIP;
    private boolean active;

    // Constructeur
    public InterfaceReseau(
            String nom,
            AdresseIP adresseIP) {

        setNom(nom);

        this.adresseIP = adresseIP;

        this.active = false;
    }

    // Getter nom
    public String getNom() {
        return nom;
    }

    // Setter nom
    public void setNom(String nom) {

        if (nom == null || nom.isEmpty()) {

            this.nom = "interface_inconnue";

        } else {

            this.nom = nom;
        }
    }

    // Getter adresse IP
    public AdresseIP getAdresseIP() {
        return adresseIP;
    }

    // Setter adresse IP
    public void setAdresseIP(AdresseIP adresseIP) {

        this.adresseIP = adresseIP;
    }

    // Vérification état
    public boolean isActive() {
        return active;
    }

    // Activation
    public void activer() {

        active = true;
    }

    // Désactivation
    public void desactiver() {

        active = false;
    }

    // Affichage
    public void afficher() {

        System.out.println("Interface : " + nom);

        if (adresseIP != null) {

            adresseIP.afficher();

        } else {

            System.out.println("Adresse IP non configurée.");
        }

        if (active) {

            System.out.println("État : active");

        } else {

            System.out.println("État : inactive");
        }
    }
}
