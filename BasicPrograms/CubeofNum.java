// Write a Java program to find the cube of a number.

import java.util.Scanner;
// public class CubeofNum {
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         System.out.println("Enter the Number: ");
//         int n = sc.nextInt();
//         int cube = n*n*n;
//         System.out.println("Cube of " + n + "is : "+cube);
//         sc.close();
//     }
// }

class CubeofNum{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number: ");
        int num = sc.nextInt();
        int cube = (int)Math.pow(num,3);
        System.out.println("Cube of " + num + "is : "+cube);
        sc.close();
    }
}


