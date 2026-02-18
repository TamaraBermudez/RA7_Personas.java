/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */



import java.util.Scanner;
import java.util.ArrayList;
import java.time.LocalDate;

/**
 *
 * @author tamar
 */
public class Inicio {

    public static void main(String[] args) {
        int opc;
        do {
            opc = ControladorPersonas.menu(); 
            switch (opc) {
                case 1: ControladorPersonas.darAlta(); break;
                case 2: ControladorPersonas.darBaja(); break;
                case 3: ControladorPersonas.modificar(); break;
                case 4: ControladorPersonas.mostrar(); break;
                case 5: ControladorPersonas.buscar(); break;
                case 6: ControladorPersonas.salir(); break;
                default: System.out.println("Opción no válida");
            }
        } while (opc != 6);
    }
}
