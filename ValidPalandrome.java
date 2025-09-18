import java.util.*;

public class ValidPalandrome {
    public static boolean Solution(String s) {
        int left = 0;
        int right = s.length() - 1;
        while (left < right) {
            while (left < right && !Character.isLetterOrDigit(s.charAt(left))) {
                left++;
            }
            while (left < right && !Character.isLetterOrDigit(s.charAt(right))) {
                right--;
            }
            if (Character.toLowerCase(s.charAt(left)) != Character.toLowerCase(s.charAt(right))) {
                return false;
            }
            right--;
            left++;
        }
        return true;
    }

    public static void main(String args[]) {
        String s;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the String : ");
        s = sc.nextLine();
        System.out.println(Solution(s));
    }
}
