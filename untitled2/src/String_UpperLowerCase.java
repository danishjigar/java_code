public class String_UpperLowerCase {
    // switching from lower to uper case with the help of toLowerCase() and toUpperCase().
    public static void main(String args []){
        String s = " this is a test. ";
        System.out.println("original: "+ s);
        String upper = s.toUpperCase();
        String lower = s.toLowerCase();
        System.out.println("Upper Case: " + upper);
        System.out.println("Lower Case:" + lower);
    }
}
