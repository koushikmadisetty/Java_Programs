// write a java program for anonymous inner class

abstract class Payment
{
	public abstract void pay();
}
class AnonymousInnerClassEx2
{
	public static void main(String args[])
	{
		Payment p = new Payment()
		{
			public void pay()
			{
				System.out.println("UPI");
			}
		};
		p.pay();
	}
}