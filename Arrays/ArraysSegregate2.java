// Write a Java program to segregate array elements?

public class ArraysSegregate2
{
	public static void main(String args[])
	{
		int arr[] = {0,1,1,0,0,1,0,1,0,1};
		
		int index = 0;
		for(int i = 0; i<arr.length; i++)
		{
			if(arr[i] ==0)
			{
				int temp = arr[i];
				arr[i] = arr[index];
				arr[index] = temp;
				index++;
			}
		}
		for(int i : arr)
		{
			System.out.print(i+" ");
		}
	}
}