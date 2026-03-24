/*
Write ajava program to convert time into seconds
input :
    Hours = 10;
    Minutes = 30;
    Seconds = 23

output:
    Total Seconds = 37823
*/ 
import java.util.Scanner;
public class TimetoSeconds{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Hours: ");
        int Hours = sc.nextInt();
        System.out.println("Enter the Minutes: ");
        int Minutes = sc.nextInt();
        System.out.println("Enter the Seconds: ");
        int Seconds = sc.nextInt();

        int TotalSeconds = (Hours * 3600) +(Minutes * 60) + Seconds;
        System.out.println("Total Seconds = " + TotalSeconds);
    }
}