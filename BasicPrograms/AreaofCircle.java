//Write a java program to find a area of circle

import java.util.Scanner;
public class AreaofCircle{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Radius : ");
        int r = sc.nextInt();

        double area = 3.14d*r*r;
        System.out.println("Area of the circle is : "+area);
        sc.close();
    }
}