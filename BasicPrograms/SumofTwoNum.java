// 1 Write a Java program to calculate the sum of two numbers entered by the user.

import java.util.Scanner;
public class SumofTwoNum {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first number: ");
        int a = sc.nextInt();
        System.out.print("Enter the second number: ");
        int b = sc.nextInt();
        int sum = a + b;
        System.out.println("The sum is : "+ sum);
        sc.close();
    }
}
