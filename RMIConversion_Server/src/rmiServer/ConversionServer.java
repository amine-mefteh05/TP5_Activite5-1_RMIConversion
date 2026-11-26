package rmiServer;

import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

import rmiService.ConversionImpl;

/**
 * Application serveur :
 *  i.   active l'annuaire RMIRegistry (port 1099),
 *  ii.  crée une instance de ConversionImpl,
 *  iii. publie la référence de cet objet dans l'annuaire.
 */
public class ConversionServer {

    public static void main(String[] args) {
        try {
            // i. Activation de l'annuaire RMI sur le port 1099
            LocateRegistry.createRegistry(1099);
            System.out.println("[Serveur] RMIRegistry démarré sur le port 1099");

            // ii. Création de l'objet distant
            ConversionImpl od = new ConversionImpl();
            System.out.println("[Serveur] Objet distant créé : " + od);

            // iii. Publication de la référence dans l'annuaire
            Naming.rebind("rmi://localhost:1099/CONV", od);
            System.out.println("[Serveur] Objet publié sous le nom rmi://localhost:1099/CONV");
            System.out.println("[Serveur] En attente des requêtes des clients...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
