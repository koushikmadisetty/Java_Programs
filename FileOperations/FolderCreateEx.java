// Write a java program for the creation of folder
import java.io.*;
class FolderCreateEx
{
	public static void main(String args[])
	{
		File f = new File("IHUB");
		System.out.println(f.exists());
		
		f.mkdir();
		System.out.println(f.exists());
	}
}