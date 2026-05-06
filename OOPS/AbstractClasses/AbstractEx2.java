// Write a java program for abstract class 

abstract class Plan
{
	//instance variable;
	protected double rate;
	
	//abstract method
	public abstract void getRate();
	
	// concrete methods
	public void calculateBillAmt(int units)
	{
		System.out.println("Total Units:"+units);
		System.out.println("Total Bill:"+(rate*units));
	}
}
class DomesticPlan extends Plan
{
	@Override
	public void getRate()
	{
		rate = 2.5d;	
	}
}
class CommercialPlan extends Plan
{
	@Override
	public void getRate()
	{
		rate = 5.0d;
	}
}
class AbstractEx2
{
	public static void main(String args[])
	{
		DomesticPlan dp = new DomesticPlan();
		dp.getRate();
		dp.calculateBillAmt(250);
		
		CommercialPlan cp = new CommercialPlan();
		cp.getRate();
		cp.calculateBillAmt(250);
	}
}

