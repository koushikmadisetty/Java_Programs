// Write a java program for interface (Anonymus Inner Class)

interface ATM
{
	public abstract void deposit();
}
class AnonymusInnerClsEx
{
	public static void main(String args[])
	{
		ATM atm = new ATM()
		{
			public void deposit()
			{
				System.out.println("From Deposit Method");
			}
		};
		atm.deposit();
	}
}