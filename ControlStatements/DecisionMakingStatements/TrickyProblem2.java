/*
    Write a Java program to calculate the shipping cost based on user input.

    The program should prompt the user to enter:
    1. Total weight of items (in kilograms)
    2. Shipping destination (domestic or international)

    Rules:

    For Domestic Orders:
    - Charge Rs.500 for upto 5kg
    - Charge Rs.100 for each additional kg

    For International Orders:
    - Charge Rs.1000 for up to 5 kg
    - Charge Rs.200 for each additional kg beyond 5 kg
    - Add an extra Rs.500 surcharge if the weight exceeds 10 kg

    Task:
    Calculate and display the total shipping charges.
*/

import java.util.Scanner;

class TrickyProblem2 {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Total weight of items (in kilograms): ");
        int item_weight = sc.nextInt();

        System.out.print("Shipping destination (domestic/international): ");
        String destination = sc.next().toLowerCase();

        int cost = 0;

        if (destination.equals("domestic")) {

            if (item_weight <= 5) {
                cost = 500;
            } else {
                cost = 500 + (item_weight - 5) * 100;
            }

        } else if (destination.equals("international")) {

            if (item_weight <= 5) {
                cost = 1000;
            } else if (item_weight <= 10) {
                cost = 1000 + (item_weight - 5) * 200;
            } else {
                cost = 1000 + (item_weight - 5) * 200 + 500; // surcharge
            }

        } else {
            System.out.println("Invalid destination");
            return;
        }

        System.out.println("Shipping Cost = Rs. " + cost);
    }
}