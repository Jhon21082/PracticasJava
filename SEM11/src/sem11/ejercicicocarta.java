package sem11;
import java.util.Random;
import java.util.Scanner;
public class ejercicicocarta {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        
        int[] numeros = {1, 2, 3, 4, 5, 6, 7, 10, 11, 12};
        String[] palos = {"oros", "copas", "espadas", "bastos"};

        int opcion = -1;

        while (opcion != 0) {
            System.out.println("\n--- MENÚ BARAJA ESPAÑOLA ---");
            System.out.println("0) Salir del programa.");
            System.out.println("1) Extraer una carta de la baraja española (con reemplazamiento) y visualizarla en la consola.");
            System.out.print("Elige una opción: ");

            
            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();

                switch (opcion) {
                    case 0:
                        System.out.println("Saliendo del programa...");
                        break;
                    case 1:
                       
                        int numeroSeleccionado = numeros[random.nextInt(numeros.length)];
                        String paloSeleccionado = palos[random.nextInt(palos.length)];

                        
                        String nombreCarta = obtenerNombreCarta(numeroSeleccionado);

                        System.out.println("-> Carta extraída: " + nombreCarta + " de " + paloSeleccionado);
                        break;
                    default:
                        System.out.println("Opción no válida. Por favor, introduce 0 o 1.");
                }
            } else {
                System.out.println("Entrada no válida. Debes introducir un número.");
                scanner.next(); 
            }
        }

        scanner.close();
    }

   
    public static String obtenerNombreCarta(int numero) {
        switch (numero) {
            case 1:
                return "as";
            case 10:
                return "sota";
            case 11:
                return "caballo";
            case 12:
                return "rey";
            default:
                return String.valueOf(numero);
        }
    }
}
	
