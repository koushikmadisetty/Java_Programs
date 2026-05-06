// Write a Java program to display even elements from given array?

public class ArrayEvenEle
{
	public static void main(String args[])
	{
		int arr[] = {1,2,4,5,6,8};
		
		for(int i : arr)
		{
			if(i % 2== 0)
			{
				System.out.print(i+" ");
			}
		}
	}
}