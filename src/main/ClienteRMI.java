package main;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;

public class ClienteRMI {

    public static void main(String[] args) {

        try {

            Registry registry =
                    LocateRegistry.getRegistry("localhost", 1099);

            BrokerServicio broker =
                    (BrokerServicio) registry.lookup("BrokerRedSocial");

            Scanner scanner = new Scanner(System.in);

            System.out.print("Usuario: ");
            String usuario = scanner.nextLine();

            System.out.print("Mensaje: ");
            String mensaje = scanner.nextLine();

            String respuesta =
                    broker.enviarPublicacion(usuario, mensaje);

            System.out.println("Servidor: " + respuesta);

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
