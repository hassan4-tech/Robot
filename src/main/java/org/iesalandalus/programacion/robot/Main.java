package org.iesalandalus.programacion.robot;

import org.iesalandalus.programacion.robot.modelo.*;
import org.iesalandalus.programacion.robot.vista.Consola;

public class Main {

    private static ControladorRobot controladorRobot;

    public static void main(String[] args) {
        int opcion;
        do {
            opcion = Consola.elegirOpcion();
            ejecutarOpcion(opcion);
        } while (opcion != 6);
    }

    private static void ejecutarOpcion(int opcion) {
        switch (opcion) {
            case 1 -> controlarRobotDefecto();
            case 2 -> controlarRobotZona();
            case 3 -> controlarRobotZonaOrientacion();
            case 4 -> controlarRobotZonaOrientacionCoordenada();
            case 5 -> ejecutarComando();
            default -> Consola.despedirse();
        }
    }

    private static void controlarRobotDefecto() {
        controladorRobot = new ControladorRobot(new Robot());
        Consola.mostrarRobot(controladorRobot);
    }

    private static void controlarRobotZona() {
        controladorRobot = new ControladorRobot(new Robot(Consola.elegirZona()));
        Consola.mostrarRobot(controladorRobot);
    }

    private static void controlarRobotZonaOrientacion() {
        controladorRobot = new ControladorRobot(new Robot(Consola.elegirZona(), Consola.elegirOrientacion()));
        Consola.mostrarRobot(controladorRobot);
    }

    private static void controlarRobotZonaOrientacionCoordenada() {
        try {
            Robot robot = new Robot(Consola.elegirZona(), Consola.elegirOrientacion(), Consola.elegirCoordenada());
            controladorRobot = new ControladorRobot(robot);
            Consola.mostrarRobot(controladorRobot);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void ejecutarComando() {
        if (controladorRobot == null) {
            System.out.println("Primero debes crear un robot.");
            return;
        }
        try {
            controladorRobot.ejecutar(Consola.elegirComando());
        } catch (RobotExcepcion e) {
            System.out.println(e.getMessage());
        }
        Consola.mostrarRobot(controladorRobot);
    }
}