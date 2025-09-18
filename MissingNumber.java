import java.util.Scanner;

public class MissingNumber {

    public static int Solution(int arr[], int size) {
        for (int i = 0; i < size; i++) {
            if (arr[i] + 1 != arr[i]) {
                return arr[i] + 1;
            }
        }
        return 0;
    }

    public static void main(String args[]) {
        int size;
        Scanner sc = new Scanner(System.in);
        size = sc.nextInt();
        int arr[] = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }
        Solution(arr, size);
        System.out.println("Missing no.: " + Solution(arr, size));
    }
}
