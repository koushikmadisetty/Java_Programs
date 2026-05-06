class ZeroArgConstructorEx
{
	ZeroArgConstructorEx()// public , private we can use
	{
		System.out.println("Constructor");
	}
	public static void main(String args[])
	{
		System.out.println("Main-Method");
		ZeroArgConstructorEx z = new ZeroArgConstructorEx();
	}
}