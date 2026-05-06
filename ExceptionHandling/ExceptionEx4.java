// write a java program to print hello world without using print statements
import java.io.*;
public class ExceptionEx4
{
	public static void main(String args[])
	{
		try
		{
			String s = "Hello World";
			System.out.write(s.getBytes());
		}
		catch (IOException ioe)
		{
			System.out.println("Exception Occured!!");
		}
	}
}