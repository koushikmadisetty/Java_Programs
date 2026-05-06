//Write a java program for the HashTable

import java.util.*;
class HashTableEx
{
	public static void main(String args[])
	{
		Hashtable ht = new Hashtable();
		ht.put(5,"five");
		ht.put(1,"one");
		ht.put(10,"ten");
		System.out.println(ht);
		
		ht.put(1,"gogo");
		System.out.println(ht);
		
		ht.put("six",6);
		System.out.println(ht);
		
		//null can't be allowed
	}
}