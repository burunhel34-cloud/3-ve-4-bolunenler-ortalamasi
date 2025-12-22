import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double kilo, boy, sonuc;

        System.out.println("lutfen kilonuzu giriniz : ");
        kilo = input.nextDouble();

        System.out.println("lutfen boyunuzu giriniz : ");
        boy = input.nextDouble();

        sonuc = kilo / (boy * boy);

        System.out.println("vucut kitle indeksiniz : " + sonuc);

    }
}