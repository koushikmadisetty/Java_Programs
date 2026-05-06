// Write a java program for data hiding

class Account
{
	private double balance = 10000d;
}
class DataHidingExample
{
	public static void main(String args[])
	{
		Account a = new Account();
		System.out.println(a.balance);
	}
}