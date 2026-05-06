//Write a java program to compare the 2 dates

import java.time.*;
class CompareTwoDates
{
	public static void main(String args[])
	{
		LocalDate date1 = LocalDate.now(); // 2026-04-18
		LocalDate date2 = LocalDate.of(2025,10,27);
		
		if(date1.compareTo(date2)>0)
			System.out.println("date 1 is greatest");
		else if(date1.compareTo(date2)<0)
			System.out.println("date 2 is greatest");
		else
			System.out.println("Both are Same");
	}
}