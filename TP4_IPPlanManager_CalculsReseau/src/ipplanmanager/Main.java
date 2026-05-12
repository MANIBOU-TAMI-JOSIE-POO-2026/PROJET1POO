/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ipplanmanager;

/**
 *
 * @author josie
 */
public class Main {
    public static void main(String[] args) {

        System.out.println("TP4 : Calculs Reseau \n");

        // Infrastructure
        InfrastructureReseau infrastructure =
                new InfrastructureReseau("Infrastructure YFY");

        // Reseaux avec differents CIDR
        ReseauIP reseauAdmin     = new ReseauIP("192.168.1.0", 24, "Reseau Administration");
        ReseauIP reseauTechnique = new ReseauIP("172.16.0.0",  16, "Reseau Technique");
        ReseauIP reseauWifi      = new ReseauIP("10.0.0.0",     8, "Reseau WiFi");
        ReseauIP reseauDMZ       = new ReseauIP("192.168.2.0", 26, "Reseau DMZ");
        ReseauIP reseauServeurs  = new ReseauIP("192.168.3.0", 28, "Reseau Serveurs");

        // Sous-reseaux
        SousReseau admin     = new SousReseau("ADMIN",    reseauAdmin);
        SousReseau tech      = new SousReseau("TECH",     reseauTechnique);
        SousReseau wifi      = new SousReseau("WIFI",     reseauWifi);
        SousReseau dmz       = new SousReseau("DMZ",      reseauDMZ);
        SousReseau serveurs  = new SousReseau("SERVEURS", reseauServeurs);

        infrastructure.ajouterSousReseau(admin);
        infrastructure.ajouterSousReseau(tech);
        infrastructure.ajouterSousReseau(wifi);
        infrastructure.ajouterSousReseau(dmz);
        infrastructure.ajouterSousReseau(serveurs);

        // Equipements
        Equipement routeur = new Equipement("R1_EDGE", "Routeur");
        routeur.ajouterInterface(new InterfaceReseau("eth0",
                new AdresseIP("192.168.1.1")));
        routeur.ajouterInterface(new InterfaceReseau("eth1",
                new AdresseIP("172.16.0.1")));

        Equipement switch1 = new Equipement("SW1_CORE", "Switch");
        switch1.ajouterInterface(new InterfaceReseau("eth0",
                new AdresseIP("192.168.2.1")));

        infrastructure.ajouterEquipement(routeur);
        infrastructure.ajouterEquipement(switch1);

        // Affichage complet avec calculs automatiques
        infrastructure.afficher();

        // Tests calculs directs
        System.out.println(" TESTS CALCULS ");
        System.out.println("/24 -> " + CalculateurReseau.calculerNombreHotes(24) + " hotes");
        System.out.println("/16 -> " + CalculateurReseau.calculerNombreHotes(16) + " hotes");
        System.out.println("/8  -> " + CalculateurReseau.calculerNombreHotes(8)  + " hotes");
        System.out.println("/26 -> " + CalculateurReseau.calculerNombreHotes(26) + " hotes");
        System.out.println();

        // Test reseau prive - travail supplementaire section 15
        System.out.println(" TEST RESEAUX PRIVES ");
        System.out.println("10.0.0.1 prive ? "      + CalculateurReseau.estReseauPrive("10.0.0.1"));
        System.out.println("172.16.0.1 prive ? "    + CalculateurReseau.estReseauPrive("172.16.0.1"));
        System.out.println("192.168.1.1 prive ? "   + CalculateurReseau.estReseauPrive("192.168.1.1"));
        System.out.println("8.8.8.8 prive ? "       + CalculateurReseau.estReseauPrive("8.8.8.8"));
    }

}
