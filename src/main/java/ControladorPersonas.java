/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author tamar
 */
public class ControladorPersonas {
   
        // La lista debe ser estática para que los métodos estáticos la vean
    private final static ArrayList<Persona> personas = new ArrayList<>();

    public static int menu() {
        Scanner sc = new Scanner(System.in);
        System.out.println("\n-- GESTION ALTAS Y BAJAS --");
        System.out.println("1) Dar de alta");
        System.out.println("2) Dar de baja");
        System.out.println("3) Modificar");
        System.out.println("4) Mostrar");
        System.out.println("5) Buscar");
        System.out.println("6) Salir");
        System.out.print("Seleccione una opción: ");
        return sc.nextInt();
    }

    public static void darAlta() {
        Scanner sc = new Scanner(System.in);
        System.out.println("¿Desea dar de alta a un empleado o cliente?");
        String tipo = sc.nextLine().toLowerCase();
        
        System.out.println("Inserte el ID de " + tipo);
        int idEspecifico = sc.nextInt();
        sc.nextLine();

        System.out.println("Inserte el nombre:");
        String nombre = sc.nextLine();

        System.out.println("Inserte el genero (M/F):");
        char genero = sc.next().charAt(0);
        
        System.out.println("Inserte la edad:");
        int edad = sc.nextInt();
        sc.nextLine();
        
        System.out.println("Inserte la direccion:");
        String direccion = sc.nextLine();

        System.out.println("Introduzca el ID único de persona:");
        int idPersona = sc.nextInt();
        sc.nextLine();
        
        // Verificamos si ya existe
        for (Persona p : personas) {
            if (p.getIdPersona() == idPersona) {
                System.err.println("Error: Esa persona ya existe.");
                return;
            }
        }

        System.out.println("¿Tiene vehiculo? (si/no)");
        String tieneVehiculo = sc.nextLine().toLowerCase();
        Vehiculo vehiculo = null;

        if (tieneVehiculo.equals("si")) { 
            System.out.println("Inserte la matricula:");
            String matricula = sc.nextLine().toUpperCase();
            vehiculo = new Vehiculo(matricula);
        }

        if (tipo.equals("empleado")) {
            System.out.println("Inserte sueldo:");
            double sueldo = sc.nextDouble();
            personas.add(new Empleado(idEspecifico, sueldo, nombre, genero, edad, direccion, idPersona, vehiculo));
            System.out.println("Empleado agregado con éxito.");
        } else {
            System.out.println("Inserte fecha (dia mes año):");
            int d = sc.nextInt(); int m = sc.nextInt(); int a = sc.nextInt();
            LocalDate fecha = LocalDate.of(a, m, d);
            sc.nextLine();
            System.out.println("¿Es VIP? (si/no)");
            boolean esVip = sc.nextLine().equalsIgnoreCase("si");
            personas.add(new Cliente(idEspecifico, fecha, esVip, nombre, genero, edad, direccion, idPersona, vehiculo));
            System.out.println("Cliente agregado con éxito.");
        }
    }

    public static void darBaja() {
        Scanner sc = new Scanner(System.in);
        System.out.println("ID de persona a borrar:");
        int id = sc.nextInt();
        personas.removeIf(p -> p.getIdPersona() == id);
        System.out.println("Proceso de baja finalizado.");
    }

    public static void mostrar() {
        if(personas.isEmpty()) System.out.println("No hay nadie en la lista.");
        for (Persona p : personas) {
            System.out.println(p.toString());
        }
    }

    public static void modificar() {
        System.out.println("Función modificar en desarrollo...");
    }

    public static void buscar() {
        System.out.println("Función buscar en desarrollo...");
    }

    public static void salir() {
        System.out.println("Cerrando programa...");
    }
}
    

