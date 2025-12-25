import java.util.*;

public class incometax {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your income (in CTC, lakhs) : ");
        double income=sc.nextFloat();

        //Income Tax Calculator
        if(income<5){
            System.out.println("Your tax percentage is NIL. You don't have to pay any tax.");
            System.out.println("Amount after Tax Deduction : "+(int)(income));
        }else if(income>5 && income<10){
            System.out.println("Your tax percentage is 20%.");
            System.out.println("Amount after Tax Deduction : "+(int)(income-0.2*income));
        }else{
            System.out.println("Your tax percentage is 30%.");
            System.out.println("Amount after Tax Deduction : "+(int)(income-0.3*income));
        }
    }
}
