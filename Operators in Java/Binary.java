import java.util.*;

public class Binary{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Pre-Requisite : A>B & A should be a multiple of B");
        System.out.print("Enter Integer Value of A:");
        int a=sc.nextInt();
        System.out.print("Enter Integer Value of B:");
        int b=sc.nextInt();

        //Addition
        int sum=a+b;
        //Subtraction
        int diff=a-b;
        //Multiplication
        int product=a*b;
        //Division
        int quotient=a/b;
        //Modulus Function
        int mod=a%b;

        System.out.println("Sum of A & B is : "+sum);
        System.out.println("Difference of A & B is : "+diff);
        System.out.println("Product of A & B is : "+product);
        System.out.println("Quotient of A & B is : "+quotient);
        System.out.println("Remainder of A & B is : "+mod);
    }
}
