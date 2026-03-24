class StaticExample
{
	//static variable
	static int i;
	//static variable
	static
	{
		i = 200;
	}
	public static void main(String args[])
	{
		System.out.println(i);
	}
}