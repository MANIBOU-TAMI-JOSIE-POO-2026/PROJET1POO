/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ipplanmanager;

import java.util.ArrayList;


/**
 *
 * @author josie
 */
public class InfrastructureReseau {
     private String nom;

    private ArrayList<Equipement> equipements;
    private ArrayList<SousReseau> sousReseaux;

    public InfrastructureReseau(String nom) {

        this.nom = nom;

        equipements = new ArrayList<>();
        sousReseaux = new ArrayList<>();
    }

    public void ajouterEquipement(Equipement equipement) {

        equipements.add(equipement);
    }

    public void ajouterSousReseau(SousReseau sousReseau) {

        sousReseaux.add(sousReseau);
    }

    public void afficherEquipements() {

        for (Equipement equipement : equipements) {

            equipement.afficher();
            System.out.println();
        }
    }

    public void afficherSousReseaux() {

        for (SousReseau sousReseau : sousReseaux) {

            sousReseau.afficher();
            System.out.println();
        }
    }

    public void rechercherEquipement(String nom) {

        boolean trouve = false;

        for (Equipement equipement : equipements) {

            if (equipement.getNom().equalsIgnoreCase(nom)) {

                System.out.println("=== EQUIPEMENT TROUVE ===");
                equipement.afficher();

                trouve = true;
            }
        }

        if (!trouve) {
            System.out.println("Equipement introuvable.");
        }
    }

    public void afficher() {

        System.out.println("Infrastructure : " + nom);

        System.out.println();
        System.out.println("===== SOUS-RESEAUX =====");

        afficherSousReseaux();

        System.out.println();
        System.out.println("===== EQUIPEMENTS =====");

        afficherEquipements();
    }
}
