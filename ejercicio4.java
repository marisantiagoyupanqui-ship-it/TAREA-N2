import java.util.Scanner;

public class ejercicio4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese calificacion (A/B/C/D/F): ");
        String letra = sc.nextLine().toUpperCase();
        char calificacion = letra.charAt(0);

        switch (calificacion) {
            case 'A':
                System.out.println("Excelente");
                break;
            case 'B':
                System.out.println("Bueno");
                break;
            case 'C':
                System.out.println("Regular");
                break;
            case 'D':
                System.out.println("Deficiente");
                break;
            case 'F':
                System.out.println("Reprobado");
                break;
            default:
                System.out.println("Calificacion no valida.");
        }

        sc.close();
    }
}