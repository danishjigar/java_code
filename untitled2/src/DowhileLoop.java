public class DowhileLoop {
    public static void main(String [] args)
    {
        int n,i, f=1;
        n=6;
        i=1;
        do {
            f = f * i;
            i++;
        }
        while (i<=n);
        System.out.println(f);
        }
    }

