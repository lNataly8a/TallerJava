package TallerJava;

import java.util.Scanner;
import java.time.Year;

public class PerfilUsuario {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Hola! Por favor ingrese su nombre: ");
        String nombre = scanner.nextLine();
        System.out.println("Ingrese su edad: ");
        int edad = scanner.nextInt();
        scanner.nextLine();
        System.out.println("Ingrese su nacionalidad: ");
        String nacionalidad = scanner.nextLine();
        System.out.println("Ingrese su ocupación: ");
        String ocupacion = scanner.nextLine();
        System.out.println("Ingrese su salario mensual: ");
        double salario = scanner.nextDouble();
        int anoActual = Year.now().getValue();
        int anoNacimiento = anoActual - edad;

        System.out.println("Su Nombre es: " + nombre);
        System.out.println("Su edad es: " + edad);
        System.out.println("Su nacionalidad es: " + nacionalidad);
        System.out.println("Su ocupacion es: " + ocupacion);
        System.out.println("Su salario es de: " + salario + " mensuales");
        System.out.println("Su Año de nacimiento es: " + anoNacimiento);
        scanner.close();
    }
}
