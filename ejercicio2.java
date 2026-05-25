import java.util.Scanner;

public class ejercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("===== CONVERSOR DE UNIDADES =====");
        System.out.println("1. Metros a Kilometros");
        System.out.println("2. Kilometros a Metros");
        System.out.println("3. Celsius a Fahrenheit");
        System.out.println("4. Fahrenheit a Celsius");
        System.out.print("Elige una opcion: ");
        int opcion = sc.nextInt();

        double resultado = 0;
        System.out.print("Ingrese el valor: ");
        double valor = sc.nextDouble();

        switch (opcion) {
            case 1:
                resultado = valor / 1000;
                System.out.println(valor + " m = " + resultado + " km");
                break;
            case 2:
                resultado = valor * 1000;
                System.out.println(valor + " km = " + resultado + " m");
                break;
            case 3:
                resultado = (valor * 1.8) + 32;
                System.out.println(valor + " °C = " + resultado + " °F");
                break;
            case 4:
                resultado = (valor - 32) / 1.8;
                System.out.println(valor + " °F = " + resultado + " °C");
                break;
            default:
                System.out.println("Opcion invalida.");
        }

        sc.close();
    }
}
