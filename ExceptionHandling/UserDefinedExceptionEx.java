// Write a java program on userdefined Exception
import java.util.Scanner;
class TooYoungException extends RuntimeException
{
	TooYoungException(String msg)
	{
		super(msg);
	}
}
class TooOldException extends RuntimeException
{
	TooOldException(String msg)
	{
		super(msg);
	}
}
class UserDefinedExceptionEx
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the age: ");
		int age  = sc.nextInt();
		
		if(age<18)
			throw new TooYoungException("you are not eligible to vote");
		else
			throw new TooOldException("you are eligible to vote");
	}
}