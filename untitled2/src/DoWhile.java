public class DoWhile {
    public static void main(String [] args) {
        int n, i, a = 0, b = 1, c;
        n = 9;
        i=3;
        do
        {
            c=a+b;
            System.out.println(c);
            a=b;
            b=c;
            i++;
        }
        while(i<=n);
    }
}
