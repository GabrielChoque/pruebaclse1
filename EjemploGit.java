import java.util.Scanner;

public class EjemploGit {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingresa el primer número: ");
        int numero1 = scanner.nextInt();

        System.out.print("Ingresa el segundo número: ");
        int numero = scanner.nextInt();

        int suma = numero1 + numero;

        System.out.println("La suma es total es : " + suma);

        scanner.close();
    }
}
