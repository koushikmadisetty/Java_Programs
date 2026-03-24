//Write a java program to convert an integer to a double and print the result.
import java.util.Scanner;
public class InttoDouble{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter an integer value: ");
        int i = sc.nextInt();
        double d = i; // Implicit type casting from int to double
        System.out.println("The double value is: " + d);
    }
}