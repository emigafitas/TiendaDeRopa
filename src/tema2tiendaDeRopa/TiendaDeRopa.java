//2026 ITESS-TICS
//Periodo Enero-Junio
//Asignatura Programacion Orientada A Objetos
//Fecha: 23/04/26
//Programador: Emily Navarrete Garcia
//Docente: Francisco Javier Montecillo 

package tema2tiendaDeRopa;

import java.util.Scanner;


public class TiendaDeRopa {

  Scanner fr = new Scanner(System.in);
    public static int NumeroMaxCamisas = 10;
    public static int NumeroMaxSudaderas = 10;

    private Camisa camisas[] = new Camisa[NumeroMaxCamisas];
    private int numeroDeCamisas = 0;

    private Sudadera sudaderas[] = new Sudadera[NumeroMaxSudaderas];
    private int numeroDeSudaderas = 0;

    public char menu() {
        System.out.println("\n------Menu Principal TiendaDeRopa------");
        System.out.println("Eliga una letra: ");
        System.out.println("A. Ver Camisas");
        System.out.println("B. Agregar Camisa");
        System.out.println("C. Ver Sudaderas");
        System.out.println("D. Agregar sudadera");
        System.out.println("E. Salir");
        System.out.print("Opcion: ");
        return fr.next().toUpperCase().charAt(0);
    }

    public void verCamisas() {
        System.out.println("\n------Modelos disponibles de camisas------");
        if (numeroDeCamisas == 0) {
            System.out.println("No hay camisas registradas");
            return;
        }
        for (int i = 0; i < numeroDeCamisas; i++) {
            System.out.println((i + 1) + ". Camisa con botones - Precio: $" + 
                    camisas[i].getPrecio());
        }
    }

    public void verSudaderas() {
        System.out.println("\n------Modelos disponibles de sudaderas------");
        if (numeroDeSudaderas == 0) {
            System.out.println("No hay sudaderas registradas");
            return;
        }
        for (int i = 0; i < numeroDeSudaderas; i++) {
            System.out.println((i + 1) + ". Sudadera con gorra - Precio: $" + 
                    sudaderas[i].getPrecio());
        }
    }

    public void agregarCamisa() {
        if (numeroDeCamisas < camisas.length) {
            camisas[numeroDeCamisas] = new Camisa(); 
            numeroDeCamisas++;
            System.out.println("Camisa agregada. Precio: $250.00");
        } else {
            System.out.println("Inventario de camisas lleno.");
        }
    }

    public void agregarSudadera() {
        if (numeroDeSudaderas < sudaderas.length) {
            sudaderas[numeroDeSudaderas] = new Sudadera(); 
            numeroDeSudaderas++;
            System.out.println("Sudadera agregada. Precio: $400.00");
        } else {
            System.out.println("Inventario de sudaderas lleno");
        }
    }

    public void app() {
        char opcion;
        do {
            opcion = menu();
            switch (opcion) {
                case 'A': verCamisas(); break;
                case 'B': agregarCamisa(); break;
                case 'C': verSudaderas(); break;
                case 'D': agregarSudadera(); break;
                case 'E': System.out.println("--------Menu---------"); break;
                default: System.out.println("Opcion no valida"); break;
            }
        } while (opcion!= 'E');
    }

    public static void main(String[] args) {
        TiendaDeRopa tienda = new TiendaDeRopa();
        tienda.app();
    }
}