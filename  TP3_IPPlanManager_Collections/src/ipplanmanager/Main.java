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

        InfrastructureReseau infrastructure =
                new InfrastructureReseau(
                        "Infrastructure YFY"
                );

        // CREATION DES RESEAUX 

        ReseauIP reseauAdmin =
                new ReseauIP(
                        "192.168.1.0",
                        24,
                        "Reseau Administration"
                );

        ReseauIP reseauTech =
                new ReseauIP(
                        "192.168.2.0",
                        24,
                        "Reseau Technique"
                );

        ReseauIP reseauWifi =
                new ReseauIP(
                        "192.168.3.0",
                        24,
                        "Reseau WIFI"
                );

        // ===== CREATION DES SOUS-RESEAUX =====

        SousReseau admin =
                new SousReseau(
                        "ADMIN",
                        reseauAdmin
                );

        SousReseau tech =
                new SousReseau(
                        "TECH",
                        reseauTech
                );

        SousReseau wifi =
                new SousReseau(
                        "WIFI",
                        reseauWifi
                );

        infrastructure.ajouterSousReseau(admin);
        infrastructure.ajouterSousReseau(tech);
        infrastructure.ajouterSousReseau(wifi);

        // ===== CREATION DES ADRESSES IP =====

        AdresseIP ip1 = new AdresseIP("192.168.1.1");
        AdresseIP ip2 = new AdresseIP("192.168.1.2");
        AdresseIP ip3 = new AdresseIP("192.168.2.1");
        AdresseIP ip4 = new AdresseIP("192.168.2.2");
        AdresseIP ip5 = new AdresseIP("192.168.3.1");
        AdresseIP ip6 = new AdresseIP("192.168.3.2");

        // ===== CREATION DES INTERFACES =====

        InterfaceReseau eth0 =
                new InterfaceReseau("eth0", ip1);

        InterfaceReseau eth1 =
                new InterfaceReseau("eth1", ip2);

        InterfaceReseau eth2 =
                new InterfaceReseau("eth2", ip3);

        InterfaceReseau eth3 =
                new InterfaceReseau("eth3", ip4);

        InterfaceReseau wlan0 =
                new InterfaceReseau("wlan0", ip5);

        InterfaceReseau wlan1 =
                new InterfaceReseau("wlan1", ip6);

        eth0.activer();
        eth1.activer();
        eth2.activer();
        eth3.activer();
        wlan0.activer();
        wlan1.activer();

        // CREATION DES EQUIPEMENTS 

        Equipement routeur =
                new Equipement(
                        "R1_EDGE",
                        "Routeur"
                );

        routeur.ajouterInterface(eth0);
        routeur.ajouterInterface(eth1);

        Equipement switch1 =
                new Equipement(
                        "SW_CORE",
                        "Switch"
                );

        switch1.ajouterInterface(eth2);

        Equipement serveur =
                new Equipement(
                        "SRV_DNS",
                        "Serveur"
                );

        serveur.ajouterInterface(eth3);

        Equipement pc1 =
                new Equipement(
                        "PC_ADMIN",
                        "Client"
                );

        pc1.ajouterInterface(wlan0);

        Equipement pc2 =
                new Equipement(
                        "PC_TECH",
                        "Client"
                );

        pc2.ajouterInterface(wlan1);

        // AJOUT DES EQUIPEMENTS 

        infrastructure.ajouterEquipement(routeur);
        infrastructure.ajouterEquipement(switch1);
        infrastructure.ajouterEquipement(serveur);
        infrastructure.ajouterEquipement(pc1);
        infrastructure.ajouterEquipement(pc2);

        // AFFICHAGE 

        infrastructure.afficher();

        // RECHERCHE 

        System.out.println();
        infrastructure.rechercherEquipement("R1_EDGE");
    }
}
