//Write a java program for swap of two number .

public class SwapofTwoNum{
    public static void main(String args[]){
        int a = 10;
        int b = 20;
        int temp;

        System.out.println("Numbers Before Swapping a = " + a + " b = " + b);

        temp = a;
        a = b;
        b = temp;

        System.out.println("Numbers After Swapping a = " + a + " b = " + b);
    }
}