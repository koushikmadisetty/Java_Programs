//Write a java program to print Hello World with out using the print statemnets .
import java.io.IOException;
public class HelloWorld{
    public static void main(String args[]) throws IOException{
        String str = "Hello World";
        System.out.write(str.getBytes());
    }
}