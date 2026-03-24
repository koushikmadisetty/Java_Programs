//write a java Program to convert char to long
import java.util.Scanner;
public class ChartoLong{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a character: ");
        char c = sc.next().charAt(0);
        long l = c; // Implicit type casting from char to long
        System.out.println("Value in long: " + l);
    }
}