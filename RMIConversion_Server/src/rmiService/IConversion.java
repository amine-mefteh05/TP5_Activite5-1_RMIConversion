package rmiService;

import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 * Interface distante du service de conversion de devises.
 * Toute méthode invocable à distance doit lever RemoteException.
 */
public interface IConversion extends Remote {

    /**
     * Convertit un montant exprimé en euros vers le dinar tunisien.
     *
     * @param mt montant en euros
     * @return montant équivalent en dinars
     */
    double convertirMontant(double mt) throws RemoteException;
}
