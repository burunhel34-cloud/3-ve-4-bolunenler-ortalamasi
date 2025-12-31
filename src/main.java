import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int sicaklik;
        System.out.println("hava sicakli nedir ?");
        sicaklik = input.nextInt();

        if (sicaklik <= 5){
            System.out.println("kayak yapmak icin musait bir gun");
        }else if (sicaklik < 25) {
            if (sicaklik > 5 && sicaklik <= 15) {
                System.out.println("sinema icin super bir gun");
            }
        if (sicaklik >= 15 && sicaklik < 25) {
            System.out.println("piknik icin super bir gun");
        }

        }
        else {
            System.out.println("yuzmek icin guzel bir gun");
        }

    }
}
