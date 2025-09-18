import java.util.*;

public class xToThePowerOfN {
    public static int Calcuate(int x, int n) {
        if (n == 0) {
            return 1;
        }
        if (x == 0) {
            return 0;
        }
        int nextterm = Calcuate(x, n - 1);
        int ans = nextterm * x;
        return ans;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter x : ");
        int x = sc.nextInt();
        System.out.print("Enter n : ");
        int n = sc.nextInt();
        System.out.println("Solution : " + Calcuate(x, n));
    }
}
