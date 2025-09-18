import java.util.*;

public class FibonacciSeries {
    public static void FS(int last, int secndlast, int nthterm) {
        if (nthterm == 0) {
            return;
        }
        int next = last + secndlast;
        System.out.println(next);
        FS(secndlast, next, nthterm - 1);
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int last = 0;
        int secndlast = 1;
        System.out.print("Enter number : ");
        int number = sc.nextInt();
        System.out.println(last);
        System.out.println(secndlast);
        FS(last, secndlast, number - 2);
    }

}
