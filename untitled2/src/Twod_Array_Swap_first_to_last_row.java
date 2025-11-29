public class Twod_Array_Swap_first_to_last_row {
    public static void main(String args[]) {
        int arr[][] = new int[3][3];
        int  k=1;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                arr[i][j] = k;
                System.out.print(arr[i][j] + " ");
                k++;
            }
            System.out.println();
        }
        System.out.println("after swap");
        for (int j = 0; j < 3; j++) {
            int t = arr[0][j];
            arr[0][j] = arr[2][j];
            arr[2][j] = t;
        }
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }}