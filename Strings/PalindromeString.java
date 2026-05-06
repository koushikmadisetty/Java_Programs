// Write a java program to check the given string is palindrome or not

class PalindromeString
{
	public static void main(String args[])
	{
		String str = "racar";
		String rev = "";
		for(int i = str.length()-1; i>=0;i--)
		{
			rev += str.charAt(i);
		}
		
		if(str.equals(rev))
			System.out.println("It is a palindrome String");
		else
			System.out.println("it is not a palindrome String");
	}
}