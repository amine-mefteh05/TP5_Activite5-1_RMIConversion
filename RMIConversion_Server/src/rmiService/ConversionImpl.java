package rmiService;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

/**
 * Implémentation du service de conversion.
 * L'héritage de UnicastRemoteObject exporte automatiquement l'objet
 * (création du stub et écoute des appels distants).
 */
public class ConversionImpl extends UnicastRemoteObject implements IConversion {

    private static final long serialVersionUID = 1L;

    /** Taux de change : 1 EUR = 3.40 TND (valeur indicative). */
    public static final double TAUX_EUR_TND = 3.40;

    public ConversionImpl() throws RemoteException {
        super();
    }

    @Override
    public double convertirMontant(double mt) throws RemoteException {
        double resultat = mt * TAUX_EUR_TND;
        System.out.println("[Serveur] Demande de conversion : " + mt + " EUR -> " + resultat + " TND");
        return resultat;
    }
}
