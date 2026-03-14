package main;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ServidorRMI {

    public static void main(String[] args) {

        try {

            ServicioRedSocial servicio =
                    new ServicioRedSocialImpl();

            BrokerServicio broker =
                    new BrokerServicioImpl(servicio);

            Registry registry = LocateRegistry.createRegistry(1099);

            registry.rebind("BrokerRedSocial", broker);

            System.out.println("Servidor RMI listo");

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
