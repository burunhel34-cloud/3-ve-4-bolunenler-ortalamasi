import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String kullaniciadi, eskisifre, yenisifre, soru;

        System.out.println("kullanici isminizi giriniz : ");
        kullaniciadi = input.nextLine();
        System.out.println("sifrenizi giriniz : ");
        eskisifre = input.nextLine();

        if (kullaniciadi.equals("iremirem")&& eskisifre.equals("780998")) {
            System.out.println("Giris Yapildi");
        }else {
            System.out.println("Hatali kullanci adi yada sifre");
            System.out.println("Sifrenizi sifirlamak istermisiniz ?\nevet yada hayir yaziniz");
            soru = input.nextLine();
            switch (soru) {
                case "evet":
                    System.out.println("Yeni sifrenizi giriniz : ");
                    yenisifre = input.nextLine();
                    if (yenisifre.equals("12345")) {
                        System.out.println("yenisifreniz eski sifreniz ile ayni olamaz! ");
                    } else {
                        System.out.println("sifreniz basariyla olusturuldu ");
                    }
                    break;
                    case "hayir":
                        break;
            }
            }

        }




    }
