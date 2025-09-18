import java.util.*;

public class Factorial {
    public static int Calculate(int number) {
        if (number == 1 || number == 0)
            return 1;
        int num_1 = Calculate(number - 1);
        int ans = number * num_1;
        return ans;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number :");
        int number = sc.nextInt();
        System.out.println("Factorical of " + number + " : " + Calculate(number));
    }
}
