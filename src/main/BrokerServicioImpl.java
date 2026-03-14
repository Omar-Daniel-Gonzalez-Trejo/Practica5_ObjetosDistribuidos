package main;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class BrokerServicioImpl extends UnicastRemoteObject
        implements BrokerServicio {

    private ServicioRedSocial servicio;

    protected BrokerServicioImpl(ServicioRedSocial servicio)
            throws RemoteException {

        super();
        this.servicio = servicio;
    }

    @Override
    public String enviarPublicacion(String usuario, String mensaje)
            throws RemoteException {

        System.out.println("Broker recibió solicitud");

        return servicio.publicarMensaje(usuario, mensaje);
    }
}
