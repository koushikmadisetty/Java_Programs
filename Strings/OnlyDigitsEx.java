// Write a java program to check the string contains only digits

class OnlyDigitsEx
{
	public static void main(String args[])
	{
		String s = "1234";
		if(s.matches("\\d+"))
			System.out.println("True");
		else
			System.out.println("False");
	}
}