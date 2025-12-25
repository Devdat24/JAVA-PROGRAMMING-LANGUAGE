import java.util.*;

public class logicalop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Integer Value of A : ");
        int a=sc.nextInt();
        System.out.print("Enter Integer Value of B : ");
        int b=sc.nextInt();

        // Logical AND
        System.out.println("Result of Logical AND : "+((a>b)&&(a<5)));

        // Logical OR
        System.out.println("Result of Logical OR : "+((a>b)||(a<5)));

        // Logical NOT
        System.out.println("Result of Logical NOT for Logical AND : "+(!((a>b)&&(a<5))));
        System.out.println("Result of Logical NOT for Logical OR : "+(!((a>b)||(a<5))));
    }
}
