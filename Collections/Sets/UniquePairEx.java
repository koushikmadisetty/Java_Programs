//Write a java program for unique pair

import java.util.*;

public class UniquePairEx
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine(); 

        Set<String> set = new LinkedHashSet<>();

        for(int i = 0; i < n; i++)
        {
            String pair = sc.nextLine().trim();
            set.add(pair);  
        }
		System.out.println(set.size());
    }
}