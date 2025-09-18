import java.util.Scanner;

public class SecondLargest {
    public static void Solution(int size, int arr[]) {
        int max = arr[0];
        int secondMax = 0;
        for (int i = 0; i < size; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        for (int i = 0; i < size; i++) {
            if (arr[i] > secondMax && arr[i] < max) {
                secondMax = arr[i];
            }
        }
        System.out.println("Second Max : " + secondMax);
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
