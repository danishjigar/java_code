public class StringBuffer_delete {
    // using delete() and deleteCharAt()
    public static void main(String args []){
        StringBuffer sb = new StringBuffer( "this is a test");
        sb.delete(4, 7);
        System.out.println("after delete: "+ sb);
        sb.deleteCharAt(0);
        System.out.println("after deleteCharAt: "+ sb);
    }
}
