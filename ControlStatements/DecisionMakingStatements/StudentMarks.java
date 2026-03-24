// Write a java Program to accept six marks of a student then find out total, average and grade

import java.util.Scanner;
class StudentMarks
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Subject 1 Marks: ");
		int a = sc.nextInt();
		System.out.println("Enter the Subject 2 Marks: ");
		int b = sc.nextInt();
		System.out.println("Enter the Subject 3 Marks: ");
		int c = sc.nextInt();
		System.out.println("Enter the Subject 4 Marks: ");
		int d = sc.nextInt();
		System.out.println("Enter the Subject 5 Marks: ");
		int e = sc.nextInt();
		System.out.println("Enter the Subject 6 Marks: ");
		int f = sc.nextInt();
		
		int Total_Marks = a+b+c+d+e+f;
		
		double average = Total_Marks/6.0;
		System.out.println("Total Marks: "+Total_Marks);
		System.out.printf("Average of Marks: %.2f \n",average);
		
		if(average >= 90)
			System.out.println("A grade");
		else if(average >= 80)
			System.out.println("B grade");
		else if(average >= 70)
			System.out.println("C grade");
		else if(average >= 60)
			System.out.println("D grade");
		else if(average >= 50)
			System.out.println("E grade");
		else if(average >= 40)
			System.out.println("F grade");
		else
			System.out.println("Fail");
	}
}