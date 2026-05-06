// Write a java program on Buffere Reader

import java.io.*;
class BufferedReaderEx
{
	public static void main(String args[])
	{
		try(BufferedReader br = new BufferedReader(new FileReader("bbb.txt"));)
		{
			String line = br.readLine();
			while(line != null)
			{
				System.out.println(line);
				line = br.readLine();
			}
		}
		catch (IOException ioe)
		{
			ioe.printStackTrace();
		}
	}
}