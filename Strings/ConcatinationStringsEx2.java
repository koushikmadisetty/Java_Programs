// Write a java program for concationation of two Strings 

class ConcatinationStringsEx2
{
	public static void main(String args[])
	{
		String s1 = "Ihub12";
		String s2 = "Talent28";
		
		String w1 = s1.replaceAll("[^A-Za-z]","");
		int n1 = Integer.parseInt(s1.replaceAll("[^0-9]",""));
		
		String w2 = s2.replaceAll("[^A-Za-z]","");
		int n2 = Integer.parseInt(s2.replaceAll("[^0-9]",""));
		
		String word = w1+w2;
		int num = n1+n2;
		
		System.out.println(word+num);
	}
}