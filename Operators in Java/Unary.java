import java.util.*;

public class Unary {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Integer Value of Num1 : ");
        int num1=sc.nextInt();

        //Pre-increment
        int b=++num1;
        System.out.println("Num1="+num1);
        System.out.println("B="+b);

        System.out.print("Enter Integer Value of Num2 : ");
        int num2=sc.nextInt();
        //Post-increment
        int c=num2++;
        System.out.println("Num2="+num2);
        System.out.println("C="+c);

        System.out.print("Enter Integer Value of Num3 : ");
        int num3=sc.nextInt();
        //Pre-decrement
        int d=--num3;
        System.out.println("Num3="+num3);
        System.out.println("D="+d);

        System.out.print("Enter Integer Value of Num4 : ");
        int num4=sc.nextInt();
        //Post-decrement
        int e=num4--;
        System.out.println("Num4="+num4);
        System.out.println("E="+e);
    }
}
