import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int a, b, c;

        System.out.print("ilk sayiyi giriniz : ");
        a = input.nextInt();
        System.out.print("ikinci sayiyi giriniz : ");
        b = input.nextInt();

        System.out.println("islem secimi yapiniz : "+"\n1-toplama"+"\n2-cikarma"+"\n3-carpma"+"\n4-bolme");
        c=input.nextInt();
        switch(c){
            case 1:
                System.out.println("toplama icin : " + ((a+b)));
                break;
                case 2:
                    System.out.println("cikarma icin : " + (a-b));
                    break;
                    case 3:
                        System.out.println("carpma icin : " + (a*b));
                        break;
                        case 4:
                            System.out.println("bolme icin : " + (a/b));
                            break;
        }








    }
}