package main;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface ServicioRedSocial extends Remote {

    String publicarMensaje(String usuario, String mensaje)
            throws RemoteException;

}