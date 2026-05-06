
class HashCodeExample
{
	public static void main(String args[])
	{
		HashCodeExample h1 = new HashCodeExample();
		HashCodeExample h2 = new HashCodeExample();
		
		System.out.println(h1.hashCode());
		System.out.println(h2.hashCode());
		
		System.out.println(h1);// HashCodeExample@HexaDecimal
		System.out.println(h2);
	}
}