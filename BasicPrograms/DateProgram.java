// Write a java program to acccept databirth from user and calulate age of user.
import java.util.Scanner;
import java.time.LocalDate;
import java.time.Period;

public class DateProgram{
    public static void main(String[] args){
        LocalDate dob = LocalDate.of(2004, 10, 05);
        System.out.println("Date of Birth: " + dob);
        LocalDate currDate = LocalDate.now();

        Period period = Period.between(dob, currDate);
        System.out.println("Age: \n" + period.getYears() + " years \n" + period.getMonths() + " months \n" + period.getDays() + " days ");
    }
}