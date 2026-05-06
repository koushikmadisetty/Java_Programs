// Write a java program for print Writer 

import java.io.*;
class PrintWriterEx
{
	public static void main(String args[])
	{
		try(PrintWriter pw = new PrintWriter("ccc.txt");)
		{
			pw.write(98);//b
			pw.println(98);
			pw.println('a');
			pw.println(true);
			pw.println(10.56);
			pw.println("Hi");
			pw.flush();
			System.out.println("Please Check the Location");
		}
		catch (IOException ioe)
		{
			ioe.printStackTrace();
		}
	}
}