package Conditional_statements;
import java.util.*;

public class calculator{
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Number 1 : ");
        int num1=sc.nextInt();
        System.out.print("Enter Number 2 : ");
        int num2=sc.nextInt();
        System.out.println("Select any one operation to be performed on the two given numbers from list below:");
        System.out.println("1. Addition\n2. Subtraction\n3. Multiplication\n4. Division\n5.Modulus");
        System.out.print("Enter your choice : ");
        int option=sc.nextInt();

        //Calculator
        switch(option){
            case 1:
                int r1=num1+num2;
                System.out.println("Result of Addition : "+r1);
                break;
            case 2:
                int r2=num1-num2;
                System.out.println("Result of Subtraction : "+r2);
                break;
            case 3:
                int r3=num1*num2;
                System.out.println("Result of Multiplication : "+r3);
                break;
            case 4:
                int r4=num1/num2;
                System.out.println("Result of Division : "+r4);
                break;
            case 5:
                int r5=num1%num2;
                System.out.println("Result of Modulus : "+r5);
                break;
            default:
                System.out.println("Invalid Option! Please enter a valid choice.");
        }
    }
}
