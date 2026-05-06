// Write a java program for Enum Methods

enum Week
{
	MON,TUE,WED,THU,FRI,SAT,SUN
}
class EnumMethodsEx
{
	public static void main(String args[])
	{
		Week[] w = Week.values();
	
		for(Week w1 : w)
		{
			System.out.println(w1);
			System.out.println(w1+" ---------- "+w1.ordinal());
		}	
	}
}