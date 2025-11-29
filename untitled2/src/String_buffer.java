public class String_buffer {
    //StringBuffer length vs capacity.
    public static void main(String args[]){
        StringBuffer sb= new StringBuffer("hello");
        System.out.println("buffer = " + sb);
        System.out.println("length = "+ sb.length());
        System.out.println("capacity = " + sb.capacity());
    }
}
