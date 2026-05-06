// Write a java program to read the file
import java.io.*;
class FileReaderEx
{
	public static void main(String args[])
	{
		try(FileReader fr = new FileReader("aaa.txt");)
		{
			int i = fr.read();
			while (i!=-1)
			{
				System.out.print((char) i);
				i = fr.read();
			}
		}
		catch(IOException ioe)
		{
			
		}
	}
}