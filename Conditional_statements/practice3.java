package Conditional_statements;
import java.util.*;

public class practice3{
    public static void main(String[] args) {
        //Question-1
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Any Random Number : ");
        int num=sc.nextInt();

        if(num>0){
            System.out.println("Number is positive");
        }else{
            System.out.println("Number is negative.");
        }

        //Question-2
        System.out.print("Enter the temperature(in degree Centigrade) : ");
        double temp=sc.nextDouble();

        if(temp>100){
            System.out.println("You have fever.");
        }else{
            System.out.println("You don't have fever.");
        }
        
        //Question-3
        System.out.print("Enter a number between 1 to 7 : ");
        int n=sc.nextInt();

        if(n>0 && n<=7){
            switch(n){
                case 1: System.out.println("Day is Monday.");
                case 2: System.out.println("Day is Tuesday.");
                case 3: System.out.println("Day is Wednesday.");
                case 4: System.out.println("Day is Thursday.");
                case 5: System.out.println("Day is Friday.");
                case 6: System.out.println("Day is Saturday.");
                case 7: System.out.println("Day is Sunday.");
                default : System.out.println("Number out of specified range!");
            }
        }else{
            System.out.println("Number out of specified range!");
        }

        //Question-5
        System.out.print("Enter a year of your choice : ");
        long year=sc.nextLong();

        if(year%4==0||year%100==0||year%400==0){
            System.out.println("Leap Year");
        }else{
            System.out.println("Not a leap year");
        }
    }
}
