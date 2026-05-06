// Write a java program for abstract class

abstract class Payment
{
	public abstract void pay();
}
class CardPayment extends Payment
{
	@Override 
	public void pay()
	{
		System.out.println("Pay Method");
	}
}
class AbstractEx1
{
	public static void main(String args[])
	{
		Payment p = new CardPayment();
		p.pay();
		
		CardPayment cp = new CardPayment();
		cp.pay();
	}
}