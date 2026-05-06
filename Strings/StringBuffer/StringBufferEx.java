// Write a java program on String Buffer cpacity

class StringBufferEx
{
	public static void main(String args[])
	{
		StringBuffer sb = new StringBuffer();
		System.out.println(sb.capacity());//16
		
		sb.append("abcdefghijklmnop");
		System.out.println(sb.capacity());//16
		
		sb.append("qt");
		System.out.println(sb.capacity());// 16+1*2 == 34
	}
}