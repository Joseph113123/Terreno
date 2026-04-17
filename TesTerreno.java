/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author josed
 */
import java.util.Scanner;

public class TesTerreno {
    public static void main(String[] args) {

        // declarar variables
        int opcion = 0;
        int numLote = 0;
        float ancho = 0.0f;
        float largo = 0.0f;

        Terreno terreno = new Terreno(); // objeto
        Scanner in = new Scanner(System.in); // aquí estaba el error

        do {
            // menú
            System.out.println("1: Captura");
            System.out.println("2: Mostrar perímetro");
            System.out.println("3: Mostrar área");
            System.out.println("4: Imprimir información");
            System.out.println("5: Salir");

            opcion = in.nextInt();

            switch (opcion) {

                case 1: // captura
                    System.out.println("Dame el NumLote:");
                    numLote = in.nextInt();
                    terreno.setNumLote(numLote);

                    System.out.println("Dame el ancho del terreno:");
                    ancho = in.nextFloat();
                    terreno.setAncho(ancho);

                    System.out.println("Dame el largo del terreno:");
                    largo = in.nextFloat();
                    terreno.setLargo(largo);
                    break;

                case 2: // perímetro
                    System.out.println("El perímetro: " + terreno.calculaPerimetro());
                    break;

                case 3: // área
                    System.out.println("El área: " + terreno.calculaArea());
                    break;

                case 4: // imprimir todo
                    terreno.imprimirTerreno();
                    break;

                case 5:
                    System.out.println("Apoco sí muy chistosito 😆");
                    break;

                default:
                    System.out.println("Opción inválida");
            }

        } while (opcion != 5);

        in.close();
    }
}