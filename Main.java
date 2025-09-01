import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Humano humano = new Humano(100L, 130L);
        Perro perro = new Perro(70L, 70L);
        Gato gato = new Gato(40L, 90L);

        Scanner opcion = new Scanner(System.in);
        int escoger;
        do {
            System.out.println("\n Opciones:");
            System.out.println("1) Información del humano");
            System.out.println("2) Información del perro");
            System.out.println("3) Información del gato");
            System.out.print("Elige: ");
            escoger = opcion.nextInt();

            switch (escoger) {
                case 1:
                    humano.mostrarInfo();
                    break;
                case 2:
                    perro.mostrarInfo();
                    break;
                case 3:
                    gato.mostrarInfo();
                    break;
                default:
                    System.out.println("Opcion invalida");
                    break;
            }
        } while (escoger != 0);
        opcion.close();
    }
}