import java.util.Scanner;

public class ejercicio10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese su rol (ADMIN / USER / GUEST): ");
        String rol = sc.nextLine().toUpperCase();

        switch (rol) {
            case "ADMIN":
                System.out.println("Acceso TOTAL");
                System.out.println("Puede modificar, eliminar, ver y configurar todo.");
                break;
            case "USER":
                System.out.println("Acceso PARCIAL");
                System.out.println("Puede ver y editar su informacion, no puede eliminar.");
                break;
            case "GUEST":
                System.out.println("Solo LECTURA");
                System.out.println("Solo puede ver informacion publica, no puede modificar.");
                break;
            default:
                System.out.println("Rol desconocido. Acceso denegado.");
        }

        sc.close();
    }
}