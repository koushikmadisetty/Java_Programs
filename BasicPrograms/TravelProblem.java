/*
Sunitha wakes up at 6:30 am and reaches school at 7:15 am
write a java program to calculate total travel in mInutes
*/
import java.util.Scanner;
public class TravelProblem{
    public static void m ain(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Time of waking up in Hours: ");
        int wakeHours = sc.nextInt();
        System.out.println("Enter the Time of waking up in Minutes: ");
        int wakeMinutes = sc.nextInt();

        System.out.println("Enter the Time of reaching school in Hours: ");
        int reachHours = sc.nextInt();
        System.out.println("Enter the Time of reaching school in Minutes: ");
        int reachMinutes = sc.nextInt();

        int travelMinutes = ((reachHours * 60) + reachMinutes) - ((wakeHours * 60) + wakeMinutes);
        System.out.println("Total Travel Time in Minutes: " + travelMinutes);
    }
}