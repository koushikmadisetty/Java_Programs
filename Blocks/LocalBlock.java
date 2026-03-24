class LocalBlock
{
	public static void main(String args[])
	{
		System.out.println("stmt-1");
		
		//local block
		{
			System.out.println("stmt-2");
		}
		System.out.println("stmt-3");
	}
}