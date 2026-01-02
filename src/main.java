import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int km,yas,yolculuk;
        double kmucreti = 0.10, normaltutar;

        System.out.println("Mesafeyi Km turunden giriniz :");
        km = input.nextInt();
        System.out.println("Yasinizi giriniz :");
        yas = input.nextInt();
        System.out.println("Yolculuk tipinizi giriniz (1 => tek yon , 2 => Gidis donus) :");
        yolculuk = input.nextInt();

        normaltutar = (km * kmucreti);

        if ((km <= 0 || yas <= 0) || (yolculuk != 1 && yolculuk != 2)) {
             System.out.println("Hatali veri girdiniz!");
        } else if ((yas > 24 && yas < 65) && (yolculuk == 2)) {
            System.out.println("Toplam tutar :" + " " +((normaltutar*2*0.8)));
        } else if ((yas > 24 && yas < 65) && (yolculuk == 1)) {
            System.out.println("Toplam tutar :" + " " + (normaltutar));
        } else if ((yas < 12 ) && (yolculuk == 2)) {
            System.out.println("Toplam tutar :" + " " + ((normaltutar*2*0.5)*0.8));
        } else if ((yas < 12 ) && (yolculuk == 1)) {
            System.out.println("Toplam tutar :" + " " + (normaltutar*0.5));
        } else if ((yas >= 65 ) && (yolculuk == 2)) {
            System.out.println("Toplam tutar :" + " " + (normaltutar*2*0.7)*0.8);
        } else if ((yas >= 65 ) && (yolculuk == 1)) {
            System.out.println("Toplam tutar :" + " " + (normaltutar*0.7));
        } else if ((yas >= 12 && yas <= 24) && (yolculuk == 2)) {
            System.out.println("Toplam tutar :" + " " + (normaltutar*2*0.9)*0.8);
        } else if ((yas >= 12 && yas <= 24) && (yolculuk == 1)) {
            System.out.println("Toplam tutar :" + " " + (normaltutar*0.9));
        }





        }
    }

