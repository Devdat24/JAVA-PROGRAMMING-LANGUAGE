package Loops;
import java.util.*;

public class printnnos {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int n=sc.nextInt();
        int counter=1;
        System.out.println("Numbers from 1 to "+n+" : ");
        
        while(counter<n+1){
            System.out.print(counter+" ");
            counter++;
        }
    }
}
