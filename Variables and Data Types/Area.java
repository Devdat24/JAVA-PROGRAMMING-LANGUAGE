import java.util.*;

public class Area {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Area of Cicle
        System.out.print("Radius(in cm)=");
        float r=sc.nextFloat();
        System.out.println("Radius(in cm):"+r);
        double area=3.14*r*r;
        System.out.println("Area of Circle(in sq. cm) is : "+area);

        //Area of Square
        System.out.print("Enter Length of Sqaure(in cm)=");
        int side=sc.nextInt();
        System.out.println("Length of Square(in cm):"+side);
        long A=side*side;
        System.out.println("Area of Square(in sq. cm) is : "+A);

        //Area of Rectangle
        System.out.print("length(in cm)=");
        int l=sc.nextInt();
        System.out.print("breadth(in cm)=");
        int b=sc.nextInt();
        System.out.println("Length of Rectangle(in cm):"+l);
        System.out.println("Breadth of Rectangle(in cm):"+b);
        long ar=l*b;
        System.out.println("Area of Rectangle(in sq. cm) is : "+ar);
    }
}
