import java.util.*;

public class Addition{
   public static void main(String[] args) {
      int a=10;
      int b=20;
      System.out.println("A="+a);
      System.out.println("B="+b);
      int c=a+b;
      System.out.println("Sum of Integer Values is : "+c);

      float x=5.5f;
      float y=4.5f;
      System.out.println("X="+x);
      System.out.println("Y="+y);
      float z=x+y;
      System.out.println("Sum of Float Values is : "+z);

      Scanner sc = new Scanner(System.in);
      System.out.print("Num1=");
      int num1=sc.nextInt();
      System.out.print("Num2=");
      int num2=sc.nextInt();
      int sum=num1+num2;
      System.out.println("Num1="+num1);
      System.out.println("Num2="+num2);
      System.out.println("Sum of Integers (Taking Inputs from User) is : "+sum);
   }
}
