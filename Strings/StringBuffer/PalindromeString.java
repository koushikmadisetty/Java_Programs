// Write a java program that given String is palindrome or not using StringBuffer

class PalindromeString
{
	public static void main(String args[])
	{
		String str = "madam";
		StringBuffer sb = new StringBuffer("madam");
		
		String rev = sb.reverse().toString();
		if(str.equals(rev))
			System.out.println("It ia palindrome String");
		else
			System.out.println("It is not a Palindrome String");
	}
}