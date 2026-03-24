/*
A Company words 10 hours per day .
Employees spends 30% of the time in meetings and the rest working in projects.
Write a java program to calculate the time spent in meetings and projects in hours.
*/
import java.util.Scanner;
public class MeetingProblem{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the total working hours per day: ");
        int totalHours = sc.nextInt();

        int meetingHours = totalHours * 30 / 100;
        int projectHours = totalHours - meetingHours;
        System.out.println("Time spent in meetings: " + meetingHours + " hours");
        System.out.println("Time spent in projects: " + projectHours + " hours");
    }
}