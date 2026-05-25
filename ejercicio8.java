import java.util.Scanner;

public class ejercicio8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese operador (AND / OR / XOR): ");
        String operador = sc.nextLine().toUpperCase();

        System.out.print("Valor 1 (true/false): ");
        boolean v1 = sc.nextBoolean();
        System.out.print("Valor 2 (true/false): ");
        boolean v2 = sc.nextBoolean();

        boolean resultado = false;
        boolean operacionCorrecta = true;

        switch (operador) {
            case "AND":
                resultado = v1 && v2;
                break;
            case "OR":
                resultado = v1 || v2;
                break;
            case "XOR":
                resultado = v1 ^ v2;
                break;
            default:
                System.out.println("Operador no reconocido.");
                operacionCorrecta = false;
        }

        if (operacionCorrecta) {
            System.out.println("Resultado: " + resultado);
        }

        sc.close();
    }
}