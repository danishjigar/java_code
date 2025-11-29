public class Fibonacci {
    public static void main(String [] args)
    {
        int n,i, a=0, b=1, c;
        n=9;
        System.out.println(a);
        System.out.println(b);
        for (i=3; i<=n; i++)
        {
            c=a+b;
            System.out.println(c);
            a=b;
            b=c;

        }
    }
}
