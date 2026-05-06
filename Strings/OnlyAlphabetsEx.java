// Write a java program to check string contains only alphabets or not

class OnlyAlphabetsEx
{
	public static void main(String args[])
	{
		String s = "Hello";
		if(s.matches("^[A-Za-z]+"))
			System.out.println("True");
		else
			System.out.println("False");
	}
}