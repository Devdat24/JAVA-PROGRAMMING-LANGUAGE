import java.util.*;

public class ternary {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Marks : ");
        float marks=sc.nextFloat();

        //Pass-Fail Test using ternary oprerator
        String result=(marks>=33)?"Pass":"Fail";
        System.out.println("Result : "+result);
    }
}