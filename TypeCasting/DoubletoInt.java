//write a java program to convert double to int
import java.util.Scanner;
public class DoubletoInt{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the double value: ");
        double d = sc.nextDouble();
        int i = (int) d; // Explicit type casting from double to int
        System.out.println("Value in int: " + i);
    }
}