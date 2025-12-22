import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double elma, armut, domates, muz, patlican, toplam, kg;

        System.out.print("Elma kac kilo ? : ");
        kg  = input.nextDouble();
        elma = kg * 3.67;

        System.out.print("Armut kac kilo ? : ");
        kg  = input.nextDouble();
        armut = kg * 2.14;

        System.out.print("Domates kac kilo ? : ");
        kg  = input.nextDouble();
        domates = kg * 1.11;

        System.out.print("Muz kac kilo ? : ");
        kg  = input.nextDouble();
        muz = kg*0.95;

        System.out.print("Patlican kac kilo ? : ");
        kg  = input.nextDouble();
        patlican = kg*5.00;

        toplam = (elma+armut+domates+muz+patlican);

        System.out.println("Toplam Tutar : " + toplam);




    }
}