enum Drinks
{
	COLA,CAMPA,COKE;
	Drinks()
	{
		System.out.println("constructor");
	}
}
class EnumEx3
{
	public static void main(String args[])
	{
		Drinks d = Drinks.CAMPA;
	}
}