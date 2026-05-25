import java.util.Scanner;

public class ejercicio6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("===== RESTAURANTE =====");
        System.out.println("1. Desayuno");
        System.out.println("2. Almuerzo");
        System.out.println("3. Cena");
        System.out.print("Elige momento del dia: ");
        int opcion = sc.nextInt();

        switch (opcion) {
            case 1:
                System.out.println("--- MENU DESAYUNO ---");
                System.out.println("1. Cafe con pan - S/. 5.00");
                System.out.println("2. Jugo con sandwich - S/. 8.00");
                System.out.print("Elige plato: ");
                int sub1 = sc.nextInt();
                switch (sub1) {
                    case 1: 
                        System.out.println("Pedido: Cafe con pan | Precio: S/. 5.00"); 
                        break;
                    case 2: 
                        System.out.println("Pedido: Jugo con sandwich | Precio: S/. 8.00"); 
                        break;
                    default: 
                        System.out.println("Plato no disponible.");
                }
                break;

            case 2:
                System.out.println("--- MENU ALMUERZO ---");
                System.out.println("1. Pollo a la brasa - S/. 15.00");
                System.out.println("2. Lomo saltado - S/. 18.00");
                System.out.print("Elige plato: ");
                int sub2 = sc.nextInt();
                switch (sub2) {
                    case 1: 
                        System.out.println("Pedido: Pollo a la brasa | Precio: S/. 15.00"); 
                        break;
                    case 2: 
                        System.out.println("Pedido: Lomo saltado | Precio: S/. 18.00"); 
                        break;
                    default: 
                        System.out.println("Plato no disponible.");
                }
                break;

            case 3:
                System.out.println("--- MENU CENA ---");
                System.out.println("1. Sopa - S/. 7.00");
                System.out.println("2. Ensalada - S/. 10.00");
                System.out.print("Elige plato: ");
                int sub3 = sc.nextInt();
                switch (sub3) {
                    case 1: 
                        System.out.println("Pedido: Sopa | Precio: S/. 7.00"); 
                        break;
                    case 2: 
                        System.out.println("Pedido: Ensalada | Precio: S/. 10.00"); 
                        break;
                    default: 
                        System.out.println("Plato no disponible.");
                }
                break;

            default:
                System.out.println("Opcion no valida.");
        }

        sc.close();
    }
}