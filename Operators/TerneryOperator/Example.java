class Example
{
	public static void main(String args[])
	{
		String a = (true)?"Hi":"Bye";
		System.out.println(a);
		
		String b = (5>20)?"True" : "False";
		System.out.println(b);
		
		char c = ('A' > 'B')? 'A':'B';
		System.out.println(c);
		
		int d = (50 > 25) ? 50:25;
		System.out.println(d);
	}
}