import java.util.Scanner;

public class Array_frequency_of_given_number {
    public static void main(String [] args) {
        int count = 0;
        System.out.println("enter the number");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = {2, 3, 5, 5, 8, 6, 3, 1, 4, 7, 0, 8};
        for (int i = 0; i <arr.length; i++) {
            if (arr[i] == n) {
                count++;
            }
        }
            if (count > 0) {
                System.out.println("frequency of the number is = " + count);
            } else if (count == 0) {
                System.out.println("data not found");



        }
    }
}
