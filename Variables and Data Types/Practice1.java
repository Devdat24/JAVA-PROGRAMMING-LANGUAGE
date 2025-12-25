import java.util.*;

public class Practice1{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        
        // Average of 3 input numbers
        System.out.print("Enter Integer Value of A:");
        int a=sc.nextInt();
        System.out.print("Enter Float Value of B:");
        float b=sc.nextFloat();
        System.out.print("Enter Double Value of C:");
        double c=sc.nextDouble();
        long avg=(long)((a+b+c)/3);
        System.out.println("Average of the inputs is : "+avg);

        // Area of Square taking sidelength as input from user
        // Done already in Area.java 

        // Bill of Items(using float data type inputs)
        System.out.print("Enter Cost of Pen(in Rupees):");
        float x=sc.nextFloat();
        System.out.print("Enter Cost of Pencil(in Rupees):");
        float y=sc.nextFloat();
        System.out.print("Enter Cost of Eraser(in Rupees):");
        float z=sc.nextFloat();
        System.out.println("Net Billing Amount includes 18% GST");
        double sum=x+y+z;
        double bill=sum+0.18*sum;
        System.out.println("Total Amount is (in Rupees) : "+bill);

        // Type Promotion
        byte bt=4;
        char ch='a';
        short s=512;
        int i=1000;
        float f=3.14f;
        double d=99.99545;
        double result=(f*bt)+(i%ch)-(d*s);
        System.out.println("Result is : "+result);

        // Error Checking
        int $=24;
        System.out.println($);
    }
}