// Write a java program to display plaindrome string from sentence

class PalindromeStringEx
{
	public static void main(String args[])
	{
		String str = "madam is racar for students";
		String[] sarr = str.split(" ");
		
		for(String s : sarr)
		{
			// reading reverse
			String rev = "";
			for(int i = s.length()-1;i>=0;i--)
			{
				rev = rev+s.charAt(i);	
			}
			if(s.equals(rev))
			{
				System.out.println(s+" ");
			}
		}
	}
}