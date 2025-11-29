public class Arrar_odd_even {
    public static void main(String[] args) {
        int i;
        double sum = 0, sum2 = 0;
        int marks[] = {55, 44, 53, 68, 71};
        for (i = 0; i <= 4; i++) {
            if (marks[i] % 2 == 0)
                sum = sum + marks[i];

            else
                sum2 = sum2 + marks[i];
        }

        System.out.println("sum of the even marks is = " + sum);
        System.out.println("sum of the 0dd marks is = " + sum2);
    }

}
