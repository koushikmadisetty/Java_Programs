// Write a java program in switch case using yeild key word

import java.util.Scanner;
class YieldExample
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the day: ");
		int day = sc.nextInt();
		
		String result = switch (day)
		{
		case 1,2,3,4,5 -> {yield "Weekday";}
		case 6,7 -> {yield "Weekend";}
		default -> {yield "invalid Input";}
		};
		System.out.println(result);
	}
}