public class Array_odd_even_count {
    public static void main(String[] args) {
        int sum = 0, sum1 = 0, count = 0, count1 = 0;
        int marks[] = {78, 59, 62, 91, 85};
        for (int i = 0; i <= 4; i++) {
            if (marks[i] % 2 == 0) {
                sum = sum + marks[i];
                count = count + 1;
            } else {
                sum1 = sum1 + marks[i];
                count1 = count1 + 1;
            }


        }
        System.out.println("even marks is= " + count);
        System.out.println(" sum of even marks is = " + sum);
        System.out.println(" odd marks is = " + count1);
        System.out.println(" sum of odd marks is = " + sum1);
    }
}




