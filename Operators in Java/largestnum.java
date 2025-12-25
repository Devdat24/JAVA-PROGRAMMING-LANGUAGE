import java.util.*;

public class largestnum {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter integer value of A : ");
        int a=sc.nextInt();
        System.out.print("Enter integer value of B : ");
        int b=sc.nextInt();

        //largest of A & B
        if(a>b){
            System.out.println("Largest Number is : "+a);
        }
        else if(a==b){
            System.out.println("Largest Number is : None(Both are equal)");
        }
        else{
            System.out.println("Largest Number is : "+b);
        }
    }
}
