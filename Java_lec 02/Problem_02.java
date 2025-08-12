import java.util.Scanner;

public class Problem_02 {

    public static void main(String[] args) {
        System.out.println("Enter the radius:");
        Scanner sc = new Scanner(System.in);
        float r = sc.nextFloat();

        double a;
        a = (3.14)*(r*r);
        System.out.println(a);


    }
}
