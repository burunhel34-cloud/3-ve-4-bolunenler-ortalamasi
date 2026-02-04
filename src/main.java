import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("lutfen sayi giriniz :");

        int sayi = input.nextInt();
        int sayac =0;
        double toplam = 0;
        double sonuc;

        for (int i = 0; i <= sayi; i++) {
            if (i % 3 == 0 || i % 4 == 0) {
                toplam += i;
                sayac++;
            }
        }
            if (sayac != 0) {
                sonuc = toplam / sayac;
                System.out.println(sonuc);
        }   else {
                System.out.println("hata !");
            }


    }
}