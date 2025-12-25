package Loops;
import java.util.*;

public class sumNnos {
    public static void main(String[] args){
        Scanner sc=new Scanner (System.in);
        System.out.print("Enter the range : ");
        int n=sc.nextInt();
        int counter=1;
        int sum=0;

        while(counter<n+1){
            sum=sum+counter;
            counter++;
        }

        System.out.println("Sum of first "+n+" natural numbers is : "+sum);
    }
}
