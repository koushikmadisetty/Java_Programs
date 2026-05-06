// Write a java program on interfacce with constants

interface Father
{
	double HT = 6.2d;
	void height();
}
interface Mother
{
	double HT = 5.8d;
	void height();
}
class Child implements Father,Mother
{
	@Override
	public void height()
	{
		double height = (Father.HT + Mother.HT)/2;
		System.out.println("Child Height: " +height);
	}
}
class InterfaceEx4
{
	public static void main(String args[])
	{
		Child c = new Child();
		c.height();
	}
}