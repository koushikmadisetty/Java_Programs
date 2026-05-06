// write a java program for multiple interfaces
interface ATM
{
	public abstract void deposit();
	public void withdrawal();
	abstract void miniStatement();
	void balanceEnquiry();
}
class ATMImpl implements ATM
{
	@Override
	public void deposit()
	{
		System.out.println("Deposit Method");
	}
	@Override
	public void withdrawal()
	{
		System.out.println("Withdrawal Mehtod");
	}
	@Override
	public void miniStatement()
	{
		System.out.println("Mini-Statement Method");
	}
	@Override
	public void balanceEnquiry()
	{
		System.out.println("Balance Enquiry Method");
	}
}
class InterfaceEx2
{
	public static void main(String args[])
	{
		ATM atm = new ATMImpl();
		atm.deposit();
		atm.withdrawal();
		atm.miniStatement();
		atm.balanceEnquiry();
	}
}