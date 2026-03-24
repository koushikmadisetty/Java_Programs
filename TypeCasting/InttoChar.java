//write a java Program to convert double to int
import java.util.Scanner;
public class InttoChar{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter an integer value: ");
        int i = sc.nextInt();
        char c = (char) i; // Explicit type casting from int to char
        System.out.println("Value in char: " + c);
    }
}