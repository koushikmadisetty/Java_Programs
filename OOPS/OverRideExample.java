// Write a java program to print hello world when we use .toString method

public class OverRideExample
{
	public static void main(String args[])
	{
		OverRideExample o = new OverRideExample();
		System.out.println(o);
	}
	@Override
	public String toString()
	{
		return "HelloWorld";
	}
}