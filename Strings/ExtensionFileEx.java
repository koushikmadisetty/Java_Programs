// Write a java program for extension of file

class ExtensionFileEx
{
	public static void main(String args[])
	{
		String str = "abc.txt";
		int index = str.indexOf(".");
		// int index = str.lastIndexOf(".");
		String result = str.substring(index+1);
		System.out.println(result);
	}
}