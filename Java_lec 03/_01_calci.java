import java.util.Scanner;

/**
 * problem_01_calci
 */
public class _01_calci {

    public static void main(String[] args) {
        System.out.println("Enter the two number:");
        Scanner sc = new Scanner(System.in);
        int op1 = sc.nextInt();
        
        int op2 = sc.nextInt();
        System.out.println("Enter the operator");
        char optr = sc.next().charAt(0);
        int result =0;

        switch (optr) {

            case '+':
                result = op1+op2;
            System.out.println("The result is: "+ result); 
            break;
            case '*': 
                result = op1*op2;
            System.out.println("The result  is: "+ result); 
            break;
                
            case '/': 
                result = op1/op2;
            System.out.println("The result  is: "+ result); 
            break;
                
            case '%': 
                result = op1%op2;
            System.out.println("The result  is: "+ result); 
            break;
                
               
            default:
                System.out.println("invalid operator");
        }

    }
}