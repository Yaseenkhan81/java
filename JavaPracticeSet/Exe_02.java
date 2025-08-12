import java.util.Scanner;

public class Exe_02 {
    static int oddSum(int n){
        int sum =0;
        for(int i = 1; i<=n; i=i+2){
            
            sum = sum +i;
        }
        return(sum);
    }
    public static void main(String[] args) {
        System.out.println(("Enter the number: "));
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = oddSum(n);
        System.out.println("The sum of odd number is "+sum);

    }
}
