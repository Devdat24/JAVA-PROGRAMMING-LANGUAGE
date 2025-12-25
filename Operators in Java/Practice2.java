public class Practice2 {
    public static void main(String[] args) {
        // Problem-1
        int x = 2, y = 5;
        int exp1 = (x * y / x);
        int exp2 = (x * (y / x));
        System.out.print(exp1 + " , ");
        System.out.println(exp2);

        // Problem-2
        int m = 200, n = 50, z = 100;
        if(m > n && n > z){
            System.out.println("Hello");
        }
        if(z > n && z < m){
            System.out.println("Java");
        }
        if((n+200) < m && (n+150) < z){
            System.out.println("Hello Java");
        }

        // Problem-3
        int p, q, r;
        p = q = r = 2;
        p += q;
        q -= r;
        r /= (p + q);
        System.out.println(p + " " + q + " " + r);

        // Problem-4
        int s = 9, t = 12;
        int a = 2, b = 4, c = 6;
        int exp = 4/3 * (s + 34) + 9 * (a + b * c) + (3 + t * (2 + a)) / (a + b*t);
        System.out.println(exp);

        // Problem-5
        int k = 10, l = 5;
        int expn1 = (l * (k / l + k / l));
        int expn2 = (l * k / l + l * k / l);
        System.out.print(expn1);
        System.out.println(" "+expn2);
    }
}
