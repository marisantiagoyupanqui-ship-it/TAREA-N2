import java.util.Scanner;

public class ejercicio7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("===== ESTACIONAMIENTO =====");
        System.out.println("1. Moto");
        System.out.println("2. Auto");
        System.out.println("3. Camion");
        System.out.print("Tipo de vehiculo: ");
        int tipo = sc.nextInt();

        System.out.print("Horas estacionado: ");
        int horas = sc.nextInt();

        double tarifaBase = 0;

        switch (tipo) {
            case 1: tarifaBase = 2.00; break;
            case 2: tarifaBase = 4.00; break;
            case 3: tarifaBase = 7.00; break;
            default: tarifaBase = -1;
        }

        if (tarifaBase > 0) {
            double total = tarifaBase * horas;
            System.out.println("Total a pagar: S/. " + total);
        } else {
            System.out.println("Tipo de vehiculo no valido.");
        }

        sc.close();
    }
}