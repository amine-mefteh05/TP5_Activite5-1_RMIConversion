package rmiClient;

import java.rmi.Naming;

import rmiService.IConversion;

/**
 * Application cliente :
 *  - cherche la référence de l'objet distant IConversion dans l'annuaire RMI,
 *  - invoque la méthode convertirMontant(500) via cette référence.
 */
public class ConversionClient {

    public static void main(String[] args) {
        try {
            // Recherche de la référence (stub) dans l'annuaire RMI
            IConversion stub = (IConversion) Naming.lookup("rmi://localhost:1099/CONV");
            System.out.println("[Client] Référence obtenue : " + stub);

            // Invocation de la méthode distante
            double montant = 500;
            double resultat = stub.convertirMontant(montant);
            System.out.println("[Client] " + montant + " EUR = " + resultat + " TND");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
