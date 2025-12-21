import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double a, b, c;
        System.out.println("Fiyati giriniz");
        a =input.nextInt();
        System.out.println("KDV`siz tutar =" + " " + a);

        if (a>=1000){
            System.out.println("KDV`li tutar =" + " " + ((a/100)*8+(a)));
            System.out.println("KDV tutari =" + " " + ((a*0.08)));
        }
        else if (a<1000){
            System.out.println("KDV`li tutar =" + " " + ((a/100)*18+(a)));
            System.out.println("KDV tutari =" + " " + ((a*0.18)));
        }
    }
}