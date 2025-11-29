public class Class_Exception {
    //Using try And Catch method.
    public static void main(String args[]) {
        int d, a;
        try { //monitor a block of code.
            d = 0;
            a = 84 / d;

            System.out.println("this will not print " );
        } catch (ArithmeticException e) { //catch divide-by-zero error.
            System.out.println("Division by zero"  );
        } finally {
            System.out.println("this will print whether the statement true or false." );
        }
    }
}
