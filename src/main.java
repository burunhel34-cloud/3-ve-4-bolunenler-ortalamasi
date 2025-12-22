import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double a, pi = 3.14, alan, cevre;

        System.out.print("Degeri giriniz : ");
        a = input.nextDouble();

        alan = pi * a * a;
        cevre = 2 * pi * a;

        System.out.println("dairenin alani : " + alan);
        System.out.println("dairenin cevresi : " + cevre);

    }
}