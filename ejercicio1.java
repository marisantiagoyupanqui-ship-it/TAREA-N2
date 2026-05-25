import java.util.Scanner;

public class ejercicio1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double saldo = 1500.0;
        int opcion;

        do {
            System.out.println("===== SISTEMA BANCARIO =====");
            System.out.println("1. Depositar");
            System.out.println("2. Retirar");
            System.out.println("3. Consultar saldo");
            System.out.println("4. Salir");
            System.out.print("Elige una opcion: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese monto a depositar: S/. ");
                    double deposito = sc.nextDouble();
                    if (deposito > 0) {
                        saldo += deposito;
                        System.out.println("Deposito realizado. Nuevo saldo: S/. " + saldo);
                    } else {
                        System.out.println("Monto invalido.");
                    }
                    break;

                case 2:
                    System.out.print("Ingrese monto a retirar: S/. ");
                    double retiro = sc.nextDouble();
                    if (retiro > saldo) {
                        System.out.println("Saldo insuficiente.");
                    } else if (retiro <= 0) {
                        System.out.println("Monto invalido.");
                    } else {
                        saldo -= retiro;
                        System.out.println("Retiro realizado. Nuevo saldo: S/. " + saldo);
                    }
                    break;

                case 3:
                    System.out.println("Saldo actual: S/. " + saldo);
                    break;

                case 4:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opcion no valida.");
            }
            System.out.println();

        } while (opcion != 4);

        sc.close();
    }
}