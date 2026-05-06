// Write a Java program to segregate array elements?
import java.util.Arrays;
class Test  
{
    public static void main(String[] args) 
    {
        int[] arr={0,1,1,0,0,1,0,1,0,1};

        Arrays.sort(arr);

        for(int i : arr)
        {
            System.out.print(i+" ");
        }
    }
}