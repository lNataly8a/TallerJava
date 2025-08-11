package TallerJava;
import java.util.Scanner;

public class Promedio {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingresa su primera nota: ");
        int nota1 = scanner.nextInt();
        System.out.println("Ingresa su Segunda nota: ");
        int nota2 = scanner.nextInt();
        System.out.println("Ingresa su Tercera nota: ");
        int nota3 = scanner.nextInt();
        double promedio = (double) (nota1 + nota2 + nota3) / 3;
        System.out.println("Su promedio es: " + promedio);
        scanner.close();
    }
}
