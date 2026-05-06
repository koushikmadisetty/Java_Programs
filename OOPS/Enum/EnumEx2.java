//write a java program for using of Enum

enum Months
{
	JAN,FEB,MAR
}
class EnumEx2
{
	public static void main(String args[])
	{
		Months m = Months.JAN;
		
		switch(m)
		{
			case JAN : System.out.println("January");break;
			case FEB : System.out.println("February");break;
			case MAR : System.out.println("March");break;
		}
	}
}