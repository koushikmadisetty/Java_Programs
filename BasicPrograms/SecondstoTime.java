// Write a java program to accept time in hours, minutes and seconds and convert it into seconds.
import java.util.Scanner;
public class SecondstoTime{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Total Seconds: ");
        int TotalSeconds = sc.nextInt();

        int Hours = TotalSeconds / 3600;
        int Minutes = (TotalSeconds % 3600) / 60;
        int Seconds = (TotalSeconds % 60);
        System.out.println("Hours: " + Hours);
        System.out.println("Minutes: " + Minutes);
        System.out.println("Seconds: " + Seconds);
    }
}