import java.util.Scanner;

public class Exe_04 {
    public static void main(String[] args) {
        System.out.println("Enter the value of x: ");
        Scanner  sc = new Scanner(System.in);
        int x = sc.nextInt();
        
        System.out.println("Enter the value of n: ");
        int n = sc.nextInt();

        int result = 1;

        for(int i=0; i<n; i++){
            result = result* x;
        }
        System.out.println("The result of "+x+"is : "+result);
    }
}
