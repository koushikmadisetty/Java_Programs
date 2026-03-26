//Write a java program to print 10 Natural Numbers without using loops

public class NaturalNumbers
{
	public static void main(String args[])
	{
		display(1);
	}
	//callie
	public static void display(int i)
	{
		if(i<=10)
		{
			System.out.print(i+" ");
			display(i+1);
		}
	}
}