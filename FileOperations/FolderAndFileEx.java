// Write a java program for create a java folder and inside that create file

import java.io.*;
class FolderAndFileEx
{
	public static void main(String args[]) throws IOException
	{
		File f1 = new File("java");
		f1.mkdir();
		
		File f2 = new File("java","abc.txt");
		f2.createNewFile();
		
		System.out.println("Check at the location");
	}
}