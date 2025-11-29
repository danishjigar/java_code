public class StringBuffer_insert {
    // demonstrate insert ().
    public static void main(String args[]){
        StringBuffer sb=new StringBuffer("i java! ");
        sb.insert(2, "like ");
        System.out.println(sb);
    }
}
