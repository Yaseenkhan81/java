import java.util.Scanner;

public class fibonacci {
   
    public static void main(String[] args) {
        System.out.print("Enter the number of terms : ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a = 0;
        int b = 1;

        System.out.print(a+ " ");

        if(n>1){
            for(int i=2; i<=n; i++){
                System.out.print(b+ " ");

                int temp = b;
                b = a+b;
                a = temp;
            
            } 
            System.out.println();
        }
        

            
        
    }
}
// import java.util.*; // Importing the Scanner class to take user input

// public class Solutions {
//     public static void main(String args[]) {
//         Scanner sc = new Scanner(System.in); // Creating a Scanner object to read input
//         System.out.print("Enter the number of terms: "); // Prompting user for input
//         int n = sc.nextInt(); // Reading the number of terms from user input
        
//         // Initialize the first two terms of the Fibonacci series
//         int a = 0; // First term
//         int b = 1; // Second term

//         // Print the first term
//         System.out.print(a + " "); // Print 0

//         // Check if n is greater than 1 to print more terms
//         if (n > 1) {
//             // Loop from 2 to n (as we have already printed the first term)
//             for (int i = 2; i <= n; i++) {
//                 System.out.print(b + " "); // Print the current term

//                 // Update the values of a and b for the next term
//                 int temp = b; // Store the current term in a temporary variable
//                 b = a + b; // Calculate the next term (sum of the last two)
//                 a = temp; // Move to the next term by updating 'a' to the previous 'b'
//             }
//         }

//         System.out.println(); // Print a newline at the end
//     }
// }
