// Write a java program on buffer writer

import java.io.*;
class BufferWriterEx
{
	public static void main(String args[])
	{
		
		try(BufferedWriter bw = new BufferedWriter(new FileWriter("bbb.txt"));)
		{
			bw.write(98);
			bw.newLine();

			char[] ch = {'a','b','c'};
			bw.write(ch);
			bw.newLine();

			bw.write("ihub");
			bw.flush(); 
			System.out.println("check the Location");
		}
		catch (IOException ioe)
		{
			ioe.printStackTrace();
		}
		
	}
}