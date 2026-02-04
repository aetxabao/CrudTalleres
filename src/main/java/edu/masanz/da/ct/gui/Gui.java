package edu.masanz.da.ct.gui;

import edu.masanz.da.ct.dto.Taller;

import java.util.Scanner;

public class Gui {

    private static Scanner scanner = new Scanner(System.in);

    public static void printMenu() {
        System.out.println("Menú");
        System.out.println("1. Crear Taller");
        System.out.println("2. Actualizar Talleres");
        System.out.println("3. Eliminar Taller");
        System.out.println("4. Buscar Taller");
        System.out.println("5. Listar Talleres");
        System.out.println("0. Salir");
        System.out.print("Opción: ");
    }

    public static int leerOpcion() {
        return Integer.parseInt(scanner.nextLine());
    }

    public static Taller leerTaller() {
        Taller taller = new Taller();
        System.out.print("Título: ");
        taller.setTitulo(scanner.nextLine());
        System.out.print("Descripción: ");
        taller.setDescripcion(scanner.nextLine());
        System.out.print("Precio: ");
        taller.setPrecio(Double.parseDouble(scanner.nextLine()));
        System.out.print("Fecha (yyyy-mm-dd): ");
        taller.setFecha(scanner.nextLine());
        System.out.print("Hora (HH:mm): ");
        taller.setHora(scanner.nextLine());
        System.out.print("Aforo: ");
        taller.setAforo(Integer.parseInt(scanner.nextLine()));
        return taller;
    }

    public static int leerNumero() {
        System.out.print("Número: ");
        return Integer.parseInt(scanner.nextLine());
    }

    public static void mostrarTaller(int numero, Taller taller) {
        System.out.println("-".repeat(50));
        if (taller != null) {
            if (numero > 0) {
                System.out.println("Taller = " + numero);
            }
            System.out.print(taller.toString());
        }else {
            System.out.println("El taller no existe");
        }
        System.out.println("-".repeat(50));
    }

    public static void mostrarTaller(Taller taller) {
        mostrarTaller(0, taller);
    }

    public static void mostrarResumenTaller(int numero, Taller taller) {
        System.out.println("-".repeat(50));
        if (taller != null) {
            System.out.printf("%2d \"%s\"\n", numero, taller.getTitulo());
        }else {
            System.out.println("El taller no existe");
        }
        System.out.println("-".repeat(50));

    }

    public static void mostrarResultado(boolean resultado) {
        if (resultado) {
            System.out.println("Ok.");
        } else {
            System.out.println("Error.");
        }
    }

}
