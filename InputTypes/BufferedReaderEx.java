// Write a java program on BufferedReader class

import java.io.*;
class BufferedReaderEx
{
	public static void main(String args[]) throws IOException
	{
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		System.out.println("Enter the name : ");
		String name = br.readLine();
		System.out.println("Welcome : "+name);
	}
}