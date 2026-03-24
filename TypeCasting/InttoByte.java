//write a java Program to convert double to int
import java.util.Scanner;
public class InttoChar{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter an integer value: ");
        int i = sc.nextInt();//130
        byte b = (byte) i; // Explicit type casting from int to byte
        System.out.println("The byte value is: " + b); // Output will be -126 due to overflow
    }
}
