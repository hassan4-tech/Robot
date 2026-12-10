package org.iesalandalus.programacion.robot.vista;

import org.iesalandalus.programacion.robot.modelo.*;
import org.iesalandalus.programacion.utilidades.Entrada;

public class Consola {

    private Consola() {
    }

    public static void mostrarMenuPrincipal() {
        System.out.println();
        System.out.println("1. Controlar un robot por defecto");
        System.out.println("2. Controlar un robot indicando su zona");
        System.out.println("3. Controlar un robot indicando su zona y orientación");
        System.out.println("4. Controlar un robot indicando su zona, orientación y coordenada");
        System.out.println("5. Ejecutar comando");
        System.out.println("6. Salir");
    }

    public static int elegirOpcion() {
        mostrarMenuPrincipal();
        int opcion;
        do {
            System.out.print("Elige una opción (1-6): ");
            opcion = Entrada.entero();
        } while (opcion < 1 || opcion > 6);
        return opcion;
    }

    public static Zona elegirZona() {
        Zona zona = null;
        do {
            try {
                System.out.print("Introduce el ancho: ");
                int ancho = Entrada.entero();
                System.out.print("Introduce el alto: ");
                int alto = Entrada.entero();
                zona = new Zona(ancho, alto);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        } while (zona == null);
        return zona;
    }

    public static void mostrarMenuOrientacion() {
        for (Orientacion orientacion : Orientacion.values()) {
            System.out.println((orientacion.ordinal() + 1) + ". " + orientacion);
        }
    }

    public static Orientacion elegirOrientacion() {
        mostrarMenuOrientacion();
        int opcion;
        do {
            System.out.print("Elige una orientación (1-8): ");
            opcion = Entrada.entero();
        } while (opcion < 1 || opcion > Orientacion.values().length);
        return Orientacion.values()[opcion - 1];
    }

    public static Coordenada elegirCoordenada() {
        System.out.print("Introduce la X: ");
        int x = Entrada.entero();
        System.out.print("Introduce la Y: ");
        int y = Entrada.entero();
        return new Coordenada(x, y);
    }

    public static char elegirComando() {
        System.out.print("Elige un comando (A, D, I): ");
        String comando = Entrada.cadena();
        return comando.isEmpty() ? ' ' : comando.charAt(0);
    }

    public static void mostrarRobot(ControladorRobot controladorRobot) {
        if (controladorRobot == null) {
            System.out.println("El robot es nulo.");
        } else {
            System.out.println(controladorRobot.getRobot());
        }
    }

    public static void despedirse() {
        System.out.println("¡Hasta pronto!");
    }
}