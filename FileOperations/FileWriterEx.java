// Write a java program for the filewriter 

import java.io.*;
class FileWriterEx
{
	public static void main(String args[])
	{
		try(FileWriter fw = new FileWriter("aaa.txt");)
		{
			fw.write(98);
			fw.write("\n");
			
			char[] ch = {'a','b','c'};
			fw.write(ch);
			fw.write("\n");
			
			fw.write("Ihub\nTalent");
			fw.flush();
			
			System.out.println("Check at the location");
		}
		catch(IOException ioe)
		{
			ioe.printStackTrace();	
		}
	}
}