// Write a java program to display number of digits, sum of digits and check it is even or odd

class EvenorOddEx
{
	public static void main(String args[])
	{
		String s = "NEX123";
		String s1 = s.replaceAll("[^0-9]","");
		System.out.println("Number of digits:" + s1.length());
		
		int sum = 0;
		for(char ch : s1.toCharArray())
		{
			//convert character to number
			int n = Character.getNumericValue(ch);
			sum += n;
		}
		System.out.println("Sum of digits: "+sum);
		System.out.println((sum%2 == 0) ? "It is even " : " It is odd ");
	}
}