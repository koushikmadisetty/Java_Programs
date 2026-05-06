/*
	Write a java program to display the string in given format
	
	input : IhUBtaLENT
	
	output : iHubTAlent
*/

public class CaseChangeEx
{
	public static void main(String args[])
	{
		String str = "IhUBtaLENT";
		char[] carr = str.toCharArray();
		for(int i = 0 ; i<carr.length;i++)
		{
			if(Character.isUpperCase(carr[i]))
			{
				carr[i] = (char)(carr[i] + 32);
			}
			else if(Character.isLowerCase(carr[i]))
			{
				carr[i] = (char)(carr[i] - 32);
			}
		}
		str = new String(carr);
		System.out.println(str);
	}
}