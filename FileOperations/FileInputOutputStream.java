// Write a java program on file input stream and outputStream

import java.io.*;
class FileInputOutputStream
{
	public static void main(String args[])
	{
		try(
			FileInputStream fis = new FileInputStream("source.txt");
			FileOutputStream fos = new FileOutputStream("destination.txt");
			)
		{
			int byteReads = 0;
			byte[] arr = new byte[50];
			
			while((byteReads = fis.read(arr)) != -1)
			{
				fos.write(arr,0,byteReads);
			}
			System.out.println("data copied");
		}
		catch (IOException ioe)
		{
			ioe.printStackTrace();
		}
	}
}