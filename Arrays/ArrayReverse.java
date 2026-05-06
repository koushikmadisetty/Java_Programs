//Write a Java program to display array elements in reverse order?

public class ArrayReverse
{
	public static void main(String args[])
	{
		int[] arr = {10,20,30,40,50};
		
		int[] arr2 = new int [arr.length];
		
		int j = 0;
		for(int i = arr.length-1; i>=0; i--)
		{
			arr2[j] = arr[i];
			j++;
		}
		for(int i : arr2)
		{
			System.out.print(i+ " ");
		}
	}
}