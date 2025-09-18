import java.util.*;

public class MaxMin {
    public static void Solution(int size, int arr[]) {
        int min = arr[0];
        int max = arr[0];
        for (int i = 0; i < size; i++) {
            if (arr[i] > max) {
                max = arr[i];
            } else if (arr[i] < min) {
                min = arr[i];
            }
        }
        System.out.println("Max : " + max);
        System.out.println("Min : " + min);
    }

    public static void main(String args[]) {
        int size;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size : ");
        size = sc.nextInt();
        int[] arr = new int[size];
        System.out.print("Enter the Element : ");
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }
        Solution(size, arr);
    }
}
