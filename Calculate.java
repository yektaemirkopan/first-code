import java.util.Scanner;

public class Calculate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the first digit: ");
        double a = sc.nextDouble();

        System.out.print("Enter the second digit: ");
        double b = sc.nextDouble();

        double result = a + b;
        System.out.println(a + " + " + b + " = " + result);

        System.out.println("Press Enter to close...");
        sc.nextLine(); // sayidan kalan satir sonunu temizler
        sc.nextLine(); // kullanici Enter'a basana kadar bekler

        sc.close();
    }
}
