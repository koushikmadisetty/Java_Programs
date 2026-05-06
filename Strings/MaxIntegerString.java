// Write a java program to find the maximum integer in a given string
// 1 kg of apple is 100 rupees and 2kg of mangoes 200 rupees

public class MaxIntegerString
{
	public static void main(String args[])
	{
		String str = "1 kg of apple is 100 rupees and 2 kg of mangoes 200 rupees";
		String[] sarr = str.split("\\D+");
		
		int max = Integer.MIN_VALUE;
		for(String s : sarr)
		{
			int n = Integer.parseInt(s);
			if(n>max)
				max = n;
		}
		System.out.println(max);
	}
}