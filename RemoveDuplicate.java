import java.util.*;

public class RemoveDuplicate {
    public static void Solution(int size, int arr[]) {
        HashSet<Integer> set = new HashSet<>();
        for (int i = 0; i < size; i++) {
            set.add(arr[i]);
        }
        System.out.println(set);
    }

    public static void main(String args[]) {
        int size;
        Scanner sc = new Scanner(System.in);
        size = sc.nextInt();
        int arr[] = new int[size];
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }
        Solution(size, arr);
    }
}
