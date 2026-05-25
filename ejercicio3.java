import java.util.Scanner;

public class ejercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("===== CALCULADORA =====");
        System.out.println("1. Sumar");
        System.out.println("2. Restar");
        System.out.println("3. Multiplicar");
        System.out.println("4. Dividir");
        System.out.println("5. Potencia");
        System.out.print("Elige operacion: ");
        int opcion = sc.nextInt();

        System.out.print("Ingrese primer numero: ");
        double n1 = sc.nextDouble();
        System.out.print("Ingrese segundo numero: ");
        double n2 = sc.nextDouble();

        double res = 0;

        switch (opcion) {
            case 1:
                res = n1 + n2;
                System.out.println("Resultado: " + res);
                break;
            case 2:
                res = n1 - n2;
                System.out.println("Resultado: " + res);
                break;
            case 3:
                res = n1 * n2;
                System.out.println("Resultado: " + res);
                break;
            case 4:
                if (n2 == 0) {
                    System.out.println("Error: Division por cero no permitida.");
                } else {
                    res = n1 / n2;
                    System.out.println("Resultado: " + res);
                }
                break;
            case 5:
                res = Math.pow(n1, n2);
                System.out.println("Resultado: " + res);
                break;
            default:
                System.out.println("Operacion invalida.");
        }

        sc.close();
    }
}