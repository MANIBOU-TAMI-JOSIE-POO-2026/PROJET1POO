/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ipplanmanager;

/**
 *
 * @author josie
 */
public class Equipement {
      private String nom;
    private String type;
    private InterfaceReseau interfacePrincipale;

    // Constructeur
    public Equipement(
            String nom,
            String type,
            InterfaceReseau interfacePrincipale) {

        setNom(nom);
        setType(type);

        this.interfacePrincipale = interfacePrincipale;
    }

    // Getter nom
    public String getNom() {
        return nom;
    }

    // Setter nom
    public void setNom(String nom) {

        if (nom == null || nom.isEmpty()) {

            this.nom = "equipement_inconnu";

        } else {

            this.nom = nom;
        }
    }

    // Getter type
    public String getType() {
        return type;
    }

    // Setter type
    public void setType(String type) {

        if (type == null || type.isEmpty()) {

            this.type = "Type inconnu";

        } else {

            this.type = type;
        }
    }

    // Getter interface
    public InterfaceReseau getInterfacePrincipale() {

        return interfacePrincipale;
    }

    // Setter interface
    public void setInterfacePrincipale(
            InterfaceReseau interfacePrincipale) {

        this.interfacePrincipale = interfacePrincipale;
    }

    // Affichage
    public void afficher() {

        System.out.println("Nom : " + nom);

        System.out.println("Type : " + type);

        if (interfacePrincipale != null) {

            interfacePrincipale.afficher();

        } else {

            System.out.println("Aucune interface configurée.");
        }
    }
  
}
