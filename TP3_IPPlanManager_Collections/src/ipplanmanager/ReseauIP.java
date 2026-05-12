/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ipplanmanager;

/**
 *
 * @author josie
 */
public class ReseauIP {
     private String adresseReseau;
    private int masque;
    private String description;

    public ReseauIP(String adresseReseau, int masque, String description) {

        this.adresseReseau = adresseReseau;
        this.masque = masque;
        this.description = description;
    }

    public void afficher() {

        System.out.println("Réseau : " + adresseReseau + "/" + masque);
        System.out.println("Description : " + description);
    }
}
