
import java.util.Scanner;

/**
 * Exe_01  3 Number Average
 */
public class Exe_01 {
    static float avg(float x,float y, float z){
        return((x+y+z)/3);

    }

    public static void main(String[] args) {
        System.out.println("Enter the 3Numbers:");
        Scanner sc = new Scanner(System.in);
        float a = sc.nextFloat();
        float b = sc.nextFloat();
        float c = sc.nextFloat();

        System.out.println("The average of 3 Numbers is "+ avg(a,b,c));
    }
}