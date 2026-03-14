package main;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class ServicioRedSocialImpl extends UnicastRemoteObject
        implements ServicioRedSocial {

    protected ServicioRedSocialImpl() throws RemoteException {
        super();
    }

    @Override
    public String publicarMensaje(String usuario, String mensaje)
            throws RemoteException {

        String resultado = "Publicación recibida de " + usuario +
                ": " + mensaje;

        System.out.println(resultado);

        return "Mensaje publicado correctamente";
    }
}
