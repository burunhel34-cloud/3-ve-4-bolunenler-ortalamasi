import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double a,b,c,d;
        System.out.println("Km degerini giriniz : ");
        a = input.nextInt();
        b = 2.20;
        c = a*b;
        d = 10;
        if (c>20){
            System.out.println(c+d);
        }
        else if (c<20){
            System.out.println(c=20);
        }

    }
}