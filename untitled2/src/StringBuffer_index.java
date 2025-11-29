import java.net.ConnectException;

public class StringBuffer_index {
    //demonstrating indexOf and lastIndexOf.
    public static void main(String args []){
        StringBuffer sb= new StringBuffer("one two one");
        int i;
        i= sb.indexOf("one");
        System.out.println("first index: "+ i);
        i= sb.lastIndexOf("one");
        System.out.println("last index : " + i);
    }
}
