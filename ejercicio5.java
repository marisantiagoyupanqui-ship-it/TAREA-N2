import java.util.Scanner;

public class ejercicio5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese numero de dia (1-7): ");
        int dia = sc.nextInt();
        String nombre = "";
        String tipo = "";

        switch (dia) {
            case 1:
                nombre = "Lunes";
                tipo = "Dia Laborable";
                break;
            case 2:
                nombre = "Martes";
                tipo = "Dia Laborable";
                break;
            case 3:
                nombre = "Miercoles";
                tipo = "Dia Laborable";
                break;
            case 4:
                nombre = "Jueves";
                tipo = "Dia Laborable";
                break;
            case 5:
                nombre = "Viernes";
                tipo = "Dia Laborable";
                break;
            case 6:
                nombre = "Sabado";
                tipo = "Fin de Semana";
                break;
            case 7:
                nombre = "Domingo";
                tipo = "Fin de Semana";
                break;
            default:
                nombre = "Desconocido";
                tipo = "Invalido";
        }

        if (!nombre.equals("Desconocido")) {
            System.out.println("Dia: " + nombre);
            System.out.println("Tipo: " + tipo);
        } else {
            System.out.println("Numero de dia incorrecto.");
        }

        sc.close();
    }
}