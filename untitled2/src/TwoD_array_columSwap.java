public class TwoD_array_columSwap {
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
        for (int i = 0; i < 3; i++) {
            int t = arr[i][0];
            arr[i][0] = arr[i][2];
            arr[i][2] = t;
        }
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }}