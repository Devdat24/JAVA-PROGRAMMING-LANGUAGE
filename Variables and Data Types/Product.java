import java.util.*;

public class Product{
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("A=");
    int a=sc.nextInt();
    System.out.print("B=");
    int b=sc.nextInt();
    System.out.println("A="+a);
    System.out.println("B="+b);
    int c=a*b;
    System.out.println("Product of Integers (Taking input from users) is : "+c);
    }
}
