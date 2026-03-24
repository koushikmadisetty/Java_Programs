//Write a java program on Final Variable
class Example1
{
	public static void main(String args[])
	{
		final int i = 10;
		i = 20; 
		i = 30;
		System.out.println(i);// C.T.E Final variable can not be updated.
	}
}