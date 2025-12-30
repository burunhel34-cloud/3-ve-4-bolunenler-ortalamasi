import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int mat, fiz, trk, kim, muz, toplam;

        System.out.print("Matematik notunu girin: ");
        mat = input.nextInt();
        if(mat<0 || mat>100){
            System.out.println("Girdiginiz not gecerli degil" + " " +(mat=0));
        }

        System.out.print("Fizik notunu girin: ");
        fiz = input.nextInt();
        if(fiz<0 || fiz>100){
            System.out.println("Girdiginiz not gecerli degil" + " " +(fiz=0));
        }

        System.out.print("Turkce notunu girin: ");
        trk = input.nextInt();
        if(trk<0 || trk>100){
            System.out.println("Girdiginiz not gecerli degil" + " " +(trk=0));
        }

        System.out.print("Kimya notunu girin: ");
        kim = input.nextInt();
        if(kim<0 || kim>100){
            System.out.println("Girdiginiz not gecerli degil" + " " +(kim=0));
        }

        System.out.print("Muzik notunu girin: ");
        muz = input.nextInt();
        if(muz<0 || muz>100){
            System.out.println("Girdiginiz not gecerli degil" + " " +(muz=0));
        }

        toplam = (mat + fiz + trk + kim + muz)/5;

        if(toplam < 55){
            System.out.println("sinifta kaldiniz");
        }else {
            System.out.println("tebrikler gectiniz");
        }
        System.out.println("ortalamaniz :"+toplam);

    }
}
