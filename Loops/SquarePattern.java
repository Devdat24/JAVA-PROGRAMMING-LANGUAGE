package Loops;
import java.util.*;

public class SquarePattern{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the range : ");
        int n=sc.nextInt();

        for(int i=0;i<n;i++){
            System.out.println("****");
        }
    }
}
