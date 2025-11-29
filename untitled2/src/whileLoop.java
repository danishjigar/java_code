public class whileLoop
{
    public static void main(String [] args) {
        int n, i, f = 1;
        n = 5;
        i = 1;
        while (i <= n) {
            f = f * i;
            i++;
        }
        System.out.println(" factorial = " +f);

    }
}
