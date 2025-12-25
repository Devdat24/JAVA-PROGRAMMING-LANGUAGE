import java.util.*;

public class oddeven {
    public static void main(String[]ars){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Integer value of a Number : ");
        int x=sc.nextInt();

        //Odd-Even Test
        if(x%2==0){
            System.out.println("This number is even.");
        }else{
            System.out.println("This number is odd.");
        }
    }
}
