//Write a java program for switch case
import java.util.Scanner;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;
public class Example9
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the option: ");
		int option = sc.nextInt();
		switch(option)
		{
			case 1:System.out.println(LocalDate.now());
				break;
			case 2:System.out.println(LocalTime.now());
				break;
			case 3:System.out.println(LocalDateTime.now());
				break;
			case 4:System.exit(0);
				break;
		}	
	}
}