// Write a java program to multiply two arrays using String Buffer

class MultiplyTwoArrays
{
	public static void main(String args[])
	{
		int[] arr1 = {5,8,2};
		int[] arr2 = {3,2};
		int a = Integer.parseInt(arrayToString(arr1));
		int b = Integer.parseInt(arrayToString(arr2));
		
		int result = a*b;
		System.out.println(result);
	}
	public static String arrayToString(int[] arr)
	{
		StringBuffer sb = new StringBuffer();
		for(int i : arr)
		{
			sb.append(i);
		}
		return sb.toString();
	}
}