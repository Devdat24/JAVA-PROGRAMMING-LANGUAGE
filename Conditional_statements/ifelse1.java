import java.util.*;

public class ifelse1 {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your age (in years) : ");
        int age=sc.nextInt();

        //if-else block
        if(age>=18){
            System.out.println("You are eligible for voting.");
        }
        else{
            System.out.println("You are underage and hence not eligible for voting.");
        }
    }
}
