// Write a java program to find the Second Heighest Element

public class ArraySecondHeighest
{
	public static void main(String args[]){
		int arr[] = {7, 5, 6, 8, 4, 9, 1};
	
		int firstEle = Integer.MIN_VALUE;
		int secondEle = Integer.MIN_VALUE;
	
		for(int i :arr)
		{
			if(i>firstEle)
			{
				secondEle = firstEle;
				firstEle = i;
			}
			else if(i > secondEle && i != firstEle)
			{
				secondEle = i;	
			}
		}
		System.out.println(secondEle);
	}
}