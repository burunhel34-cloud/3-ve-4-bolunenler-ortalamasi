import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        int a, b, c, d, e, f, g;
        Scanner input = new Scanner(System.in);
        System.out.print("Matematik notunuzu girin");
        a = input.nextInt();
        System.out.print("Turkce notunuzu girin");
        b = input.nextInt();
        System.out.print("Kimya notunuzu girin");
        c = input.nextInt();
        System.out.print("Fizik notunuzu girin");
        d = input.nextInt();
        System.out.print("Muzik notunuzu girin");
        e = input.nextInt();
        System.out.print("Bilgisayar notunuzu girin");
        f = input.nextInt();
        g = (a+b+c+d+e+f)/(6);
        if (g<60){
            System.out.println("kaldiniz daha fazla calisin");
        }
        else if (g>60){
            System.out.println("gectiniz tebrikler!");
        }
        System.out.print(g);
    }
}
