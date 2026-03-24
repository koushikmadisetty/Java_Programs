/* 
A frog felt down in a well of 100 meters. every time tries to come out from the well
Frog jumps 2 meters and roll back 1 meter write a java program to findout in howmany days
frog can come out from the well
*/

import java.util.Scanner;
public class TrickyQuestion
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the well length: ");
		int wellLength = sc.nextInt();
		System.out.println("Enter the Frog Jump height: ");
		int jumps = sc.nextInt();
		System.out.println("Enter the Rollback: ");
		int rollBack = sc.nextInt();
		
		int days = 0;
		int currentPosition = 0;
		
		while (currentPosition < wellLength)
		{
			currentPosition += jumps;
			if(currentPosition > wellLength)
			{
				break;
			}
			currentPosition -= rollBack;
			days++;
		}
		System.out.println("In " + days  +" days frog will get out of the well"); 
	}
}