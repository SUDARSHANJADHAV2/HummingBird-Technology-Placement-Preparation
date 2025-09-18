import java.util.HashSet;
import java.util.Scanner;

public class Intersection {
    public static int Solution(int arr1[], int arr2[]) {
        HashSet<Integer> set = new HashSet<>();
        for (int i = 0; i < arr1.length; i++) {
            set.add(arr1[i]);
        }
        for (int i = 0; i < arr2.length; i++) {
            if (set.contains(arr2[i])) {
                return arr2[i];
            }
        }
        return 0;
    }

    public static void main(String args[]) {
        int size1;
        int size2;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the  size for first array : ");
        size1 = sc.nextInt();
        System.out.print("Enter the  size for second array : ");
        size2 = sc.nextInt();

        int arr1[] = new int[size1];
        int arr2[] = new int[size1];
        System.out.print("Enter the elements for first array  : ");
        for (int i = 0; i < size1; i++) {
            arr1[i] = sc.nextInt();
        }
        System.out.print("Enter the elements for second array  : ");
        for (int i = 0; i < size2; i++) {
            arr2[i] = sc.nextInt();
        }

        System.out.println("Common Element : " + Solution(arr1, arr2));
    }
}
