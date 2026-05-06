// Write a java program to count number of two's

class CountTwo
{
	public static void main(String args[])
	{
		int n = 22;
		StringBuffer sb = new StringBuffer();
		
		for(int i = 1; i<=n; i++)
		{
			sb.append(i);
		}
		//System.out.println(sb.toString());
		int count = 0;
		for(int i = 0; i<sb.length();i++)
		{
			if(sb.charAt(i) == '2')
			{
				count++;
			}
		}
		System.out.println(count);
	}
}