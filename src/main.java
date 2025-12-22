import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double c; int a, b;
        System.out.println("1. degeri giriniz : ");
        a = input.nextInt();
        System.out.println("2. degeri giriniz : ");
        b = input.nextInt();
        c = Math.sqrt((a*a)+(b*b));
        System.out.println(c);

    }
}