// write a java Program to convert byte to int
import java.util.Scanner;
public class BytetoInt{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value: ");
        byte b = sc.nextByte();
        int i = b; // Implicit type casting from byte to int
        System.out.println("Value in int: " + i);

    }
}