public class StringBuffer_delete2 {
    // using delete() and deleteCharAt()
    public static void main(String args []){
        StringBuffer sb = new StringBuffer( "java is good programming language");
        sb.delete(8, 13);
        System.out.println("after delete: "+ sb);

    }
}

