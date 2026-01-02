import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);


        int dogumyili, sonuc;

        System.out.print("Dogum yilinizi giriniz : ");
        dogumyili = input.nextInt();

        sonuc = dogumyili % 12;

        switch (sonuc) {
            case 0:
                System.out.println("Cin Zodyagi burcunuz : Maymun");
                break;
            case 1:
                System.out.println("Cin Zodyagi burcunuz : Horoz");
                break;
            case 2:
                System.out.println("Cin Zodyagi burcunuz : Kopek");
                break;
            case 3:
                System.out.println("Cin Zodyagi burcunuz : Domuz");
                break;
            case 4:
                System.out.println("Cin Zodyagi burcunuz : Fare");
                break;
            case 5:
                System.out.println("Cin Zodyagi burcunuz : Okuz");
                break;
            case 6:
                System.out.println("Cin Zodyagi burcunuz : Kaplan");
                break;
            case 7:
                System.out.println("Cin Zodyagi burcunuz : Tavsan");
                break;
            case 8:
                System.out.println("Cin Zodyagi burcunuz : Ejderha");
                break;
            case 9:
                System.out.println("Cin Zodyagi burcunuz : Yilan");
                break;
            case 10:
                System.out.println("Cin Zodyagi burcunuz : At");
                break;
            case 11:
                System.out.println("Cin Zodyagi burcunuz : Koyun");
                break;
        }








    }
    }

