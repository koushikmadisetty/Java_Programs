//Write a Java program to display prime elements from given array?

public class ArrayPrimeEle
{
	public static void main(String args[])
	{
		int arr[] = {2, 1, 4, 3, 7,8};
		
		for(int n : arr)
		{
			boolean flag = true;
			for(int i = 2; i<=n/2; i++)
			{
				if(n%i == 0)
				{
					flag = false;
					break;
				}
			}
			if(flag == true)
				System.out.println(n+ " ");
		}
	}
}