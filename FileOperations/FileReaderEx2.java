// Write a java program for the file reader using char array

import java.io.*;
class FileReaderEx2
{
	public static void main(String args[])
	{
		try(FileReader fr = new FileReader("aaa.txt");)
		{
			char[] ch = new char[40];
			fr.read(ch);
			
			for(char c : ch)
			{
				System.out.print(c);
			}
		}
		catch (IOException ioe)
		{
			ioe.printStackTrace();
		}
	}
}