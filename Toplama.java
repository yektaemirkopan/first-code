import java.util.Scanner;

public class Toplama {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Birinci sayiyi girin: ");
        double a = sc.nextDouble();

        System.out.print("Ikinci sayiyi girin: ");
        double b = sc.nextDouble();

        double sonuc = a + b;
        System.out.println(a + " + " + b + " = " + sonuc);

        System.out.println("Kapatmak icin Enter tusuna basin...");
        sc.nextLine(); // sayidan kalan satir sonunu temizler
        sc.nextLine(); // kullanici Enter'a basana kadar bekler

        sc.close();
    }
}
