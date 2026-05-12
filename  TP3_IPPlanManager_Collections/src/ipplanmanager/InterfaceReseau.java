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

    public InterfaceReseau(String nom, AdresseIP adresseIP) {
        this.nom = nom;
        this.adresseIP = adresseIP;
        this.active = false;
    }

    public void activer() {
        active = true;
    }

    public void desactiver() {
        active = false;
    }

    public void afficher() {

        System.out.println("Interface : " + nom);

        if (adresseIP != null) {
            adresseIP.afficher();
        }

        System.out.println("Etat : " + (active ? "ACTIVE" : "INACTIVE"));
    }
}
