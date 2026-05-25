import java.util.Scanner;

public class ejercicio9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese numero de mes (1-12): ");
        int mes = sc.nextInt();
        String nombreMes = "";
        int dias = 0;

        switch (mes) {
            case 1: nombreMes = "Enero"; dias = 31; break;
            case 2: nombreMes = "Febrero"; dias = 28; break;
            case 3: nombreMes = "Marzo"; dias = 31; break;
            case 4: nombreMes = "Abril"; dias = 30; break;
            case 5: nombreMes = "Mayo"; dias = 31; break;
            case 6: nombreMes = "Junio"; dias = 30; break;
            case 7: nombreMes = "Julio"; dias = 31; break;
            case 8: nombreMes = "Agosto"; dias = 31; break;
            case 9: nombreMes = "Septiembre"; dias = 30; break;
            case 10: nombreMes = "Octubre"; dias = 31; break;
            case 11: nombreMes = "Noviembre"; dias = 30; break;
            case 12: nombreMes = "Diciembre"; dias = 31; break;
            default: nombreMes = "Invalido";
        }

        if (!nombreMes.equals("Invalido")) {
            System.out.println("Mes: " + nombreMes);
            System.out.println("Dias: " + dias);
        } else {
            System.out.println("Numero de mes incorrecto.");
        }

        sc.close();
    }
}