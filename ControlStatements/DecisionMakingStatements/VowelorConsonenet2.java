// Write a java program to find the vowel or consonent using switch case
import java.util.Scanner;
class VowelorConsonenet2
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Alphabet: ");
		char ch = sc.next().charAt(0);
		
		ch = Character.toLowerCase(ch);
		
		switch(ch)
		{
			case 'a','e','i','o','u' -> {System.out.println("It is a vowel");}
			default -> {System.out.println("It is a consonent");}
		}
	}
}