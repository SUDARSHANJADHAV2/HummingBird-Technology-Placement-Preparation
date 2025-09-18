import java.util.Scanner;

public class RotateArray {
    public void Solution(int arr[], int size, int noOfRound) {
        noOfRound = noOfRound % size;
        reverse(arr, 0, noOfRound - 1);
        reverse(arr, 0, size - 1);
        reverse(arr, size, noOfRound - 1);
    }

    private void reverse(int num[], int start, int end) {
        while (start < end) {
            int temp = num[start];
            num[start] = num[end];
            num[end] = temp;
            start++;
            end--;
        }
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
        int noOfRound;
        System.out.print("Enter the number of rotating : ");
        noOfRound = sc.nextInt();
        RotateArray ra = new RotateArray();
        ra.Solution(arr, size, noOfRound);
        System.out.println("Rotated Array : ");
        for (int i = 0; i < size; i++) {
            System.out.print(arr[i]);
        }
    }
}
