//Write a java Program to accept distance and time from user and calculate average speed of the car.
import java.util.Scanner;
public class AvgSpeed{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enmter the Distance: ");
        int distance = sc.nextInt();
        System.out.println("Enter the Time: ");
        int time = sc.nextInt();

        int avgSpeed = distance / time;
        System.out.println("Average Speed: " + avgSpeed);
    }
}