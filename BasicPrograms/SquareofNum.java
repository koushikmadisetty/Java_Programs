// write a java program to find the square of a number

import java.util.Scanner;
public class SquareofNum{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number: ");
        int n = sc.nextInt();
        int square = n*n;
        System.out.println("The Square of "+ n + " is : " + square);
        sc.close();
    }
}