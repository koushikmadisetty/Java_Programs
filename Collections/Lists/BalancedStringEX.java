//Write a java program that given String is a balanced String or not

import java.util.*;

class BalancedStringEX
{
	public static void main(String args[])
	{
		String str = "{[()]}";
		if(isBalanced(str.toCharArray()))
			System.out.println("It is Balanced String");
		else
			System.out.println("It is not Balanced String");
	}
	public static boolean isBalanced(char[] carr)
	{
		Stack<Character> stack = new Stack<>();
		
		for(int i = 0; i<carr.length;i++)
		{
			char ch = carr[i];
			
			if(ch == '{' || ch == '[' || ch == '(' )
			{
				stack.push(ch);
			}
			else if (ch == ')' && !stack.isEmpty() && stack.peek() == '(')
			{
				stack.pop();
			}
			else if(ch == ']' && !stack.isEmpty() && stack.peek() == '[')
			{
				stack.pop();
			}
			else if(ch == '}' && !stack.isEmpty() && stack.peek() == '{')
			{
				stack.pop();
			}
			else
			{
				return false;
			}
		}
		return stack.isEmpty();
	}
}