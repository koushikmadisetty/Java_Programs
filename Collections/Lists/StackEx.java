//Write a java program on Stack 

import java.util.*;
class StackEx
{
	public static void main(String args[])
	{
		Stack<String> s = new Stack<>();
		s.push("A");
		s.push("B");
		s.push("C");
		System.out.println(s);
		
		System.out.println(s.peek());
		
		
		s.pop();
		System.out.println(s);
		
		System.out.println(s.search("Z"));
		System.out.println(s.search("A"));
	}
}