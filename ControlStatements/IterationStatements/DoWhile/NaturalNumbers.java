import java.util.Scanner;
class NaturalNumbers
{
	public static void main(String args[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the range : ");
		int n = sc.nextInt();
		
		int i = 1;
		do
		{
			System.out.println(i +" ");
			i++;
		}
		while (i<=n);
	}
}