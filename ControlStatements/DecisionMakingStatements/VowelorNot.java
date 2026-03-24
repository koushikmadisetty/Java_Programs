// Write a java program to find the given char is even or not 

import java.util.Scanner;
class VowelorNot
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Character :");
		char ch = sc.next().charAt(0);
		
		if(ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U'|| 
			ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u')
			System.out.println(ch + " is a Vowel ");
		else
			System.out.println(ch + " is a Consonent ");
	}
}