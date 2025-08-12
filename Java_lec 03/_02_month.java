
import java.util.Scanner;

public class _02_month {
    public static void main(String[] args) {
        System.out.println("Enter the month number");
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();

        switch (number) {
            case 1:
            System.out.println("January is Month :"+number);
                break;
            case 2:
            System.out.println("february is Month "+number);
                break;
            case 3:
            System.out.println("March is Month "+number);
                break;
            case 4:
            System.out.println("April is Month "+number);
                break;
            case 5:
            System.out.println("May is Month "+number);
                break;
            case 6:
            System.out.println("June is Month "+number);
                break;
            case 7:
            System.out.println("july is Month "+number);
                break;
            case 8:
            System.out.println("August is Month "+number);
                break;
            case 9:
            System.out.println("September is Month "+number);
                break;
            case 10:
            System.out.println("October is Month "+number);
                break;
            case 11:
            System.out.println("November is Month "+number);
                break;
            case 12:
            System.out.println("December is Month "+number);
                break;
                

            default:
                throw new AssertionError();
        }
    }
}
