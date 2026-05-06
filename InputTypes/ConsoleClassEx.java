// Write a java program to take input from the console class

import java.io.*;
class ConsoleClassEx
{
	public static void main(String args[]) throws IOException
	{
		Console c = System.console();
		System.out.println("Enter the name : ");
		String name = c.readLine();
		System.out.println("Welcome :"+name);
	}
}