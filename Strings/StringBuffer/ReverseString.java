// Write a java program to reverse a String using String Buffer

class ReverseString
{
	public static void main(String args[])
	{
		String str = "hello";
		StringBuffer sb = new StringBuffer(str);
		
		String rev = sb.reverse().toString();
		System.out.println(rev);
	}
}