/*
	Write a java program to display the string in a given format
	input : ABBCCCDDDD
	output : A1B2C3D4
*/

class RepetationEx2
{
	public static void main(String args[])
	{
		String str = "ABBCCCDDDD";
		int count = 1;
		String result = "";
		for(int i = 0; i<str.length();i++)
		{
			if(i<str.length() -1 && str.charAt(i) == str.charAt(i+1))
			{
				count++;
			}
			else
			{
				result += str.charAt(i);
				result += count;
				count = 1;
			}
		}
		System.out.println(result);
	}
}