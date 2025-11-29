public class StringBuffer_replace {
    // using replace method.
    public static void main(String args []){
        StringBuffer sb = new StringBuffer( "this is a test");
        System.out.println("Before replace: "+ sb);
        sb.replace(5, 7, "was");
        System.out.println("After repalace: " + sb);

    }
}

