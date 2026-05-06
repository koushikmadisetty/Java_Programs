// Write a java program on anonymus array

public class AnonymusArray
{
	public static void main(String args[])
	{
		sum(new int[]{10,20,30});
	}
	public static void sum(int[] arr)
	{
		int sum = 0;
		for(int i : arr)
		{
			sum+=i;
		}
		System.out.print(sum);
	}
}