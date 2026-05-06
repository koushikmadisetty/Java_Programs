// Write a java program for interfaces

interface ATM
{
	public abstract void deposit();
}
class ATMImpl implements ATM
{
	@Override
	public void deposit()
	{
		System.out.println("Deposit Method");
	}
}
class InterfaceEx
{
	public static void main(String args[])
	{
		ATM atm = new ATMImpl();
		atm.deposit();
	}
}