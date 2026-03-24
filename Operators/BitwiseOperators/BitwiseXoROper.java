class BitwiseXoROper
{
	public static void main(String args[])
	{
		int a = 7, b = 13;
		int c = a ^ b;
		System.out.println(c);
	}
}

/*
	7   - 0111
	13  - 1101
	---------
	(^) - 1010
*/