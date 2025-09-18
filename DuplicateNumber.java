import java.util.*;

class DuplicateNumber {
    public static void main(String[] args) {
        int arr[] = { 1, 3, 5, 2, 2, 4 };
        Arrays.sort(arr);
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i] == arr[i + 1]) {
                System.out.println(arr[i]);
            }
        }
    }
}