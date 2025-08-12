
import java.util.Scanner;

public class marks_with_Dowhile {
    public static void main(String[] args) {
       
        Scanner sc = new Scanner(System.in);
        int choice;
        
            do { 
                System.out.println("Enter the marks");
               int marks = sc.nextInt();
               if(marks >= 90 && marks<=100){
                System.out.println("This is Good");
            } else if(marks >= 60 && marks<=89){
                System.out.println("This is also  Good");
            }
            else if(marks >= 0 && marks<=59){
                System.out.println("fail");

            }else{
                System.out.println("Invalid ");

            }
            System.out.println("Want to continue?");
            choice = sc.nextInt();

            } while (choice == 1);
            
        
        
    }
}
