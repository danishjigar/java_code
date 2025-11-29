public class String_triangle {
    // making a pattern using string.
    public static void main(String args[]) {
        char str[] = {'J','A','V','A'};
        String s = new String(str);
        int length = s.length();
        int i, j;
        for (i = 0; i <s.length(); i++) {
            for (j = 0; j <= i; j++) {
                System.out.print(str[j]);
            }
            System.out.println(" ");
        }
    }

}