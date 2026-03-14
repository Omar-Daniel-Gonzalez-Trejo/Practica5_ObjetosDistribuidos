package main;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface BrokerServicio extends Remote {

    String enviarPublicacion(String usuario, String mensaje)
            throws RemoteException;

}

