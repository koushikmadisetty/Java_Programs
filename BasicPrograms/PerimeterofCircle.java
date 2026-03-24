//Write a java program to find the Perimeter of a circle 

import java.util.Scanner;
public class PerimeterofCircle{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Radius of Circle: ");
        int r = sc.nextInt();

        double perimeter = 2 * Math.PI * r;
        System.out.printf("Perimeter of Circle : %.2f",perimeter);
        sc.close();
    }
}