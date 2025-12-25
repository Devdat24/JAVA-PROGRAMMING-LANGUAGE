import java.util.*;

public class largest3num {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Value of A : ");
        int a=sc.nextInt();
        System.out.print("Enter Value of B : ");
        int b=sc.nextInt();
        System.out.print("Enter Value of C : ");
        int c=sc.nextInt();

        //Largest of 3 numbers
        if(a>=b && a>=c){
            System.out.println("Largest Number amongst the three is : "+a);
        }else if(b>=c){
            System.out.println("Largest Number amongst the three is : "+b);
        }else{
            System.out.println("Largest Number amongst the three is : "+c);
        }
    }
}
