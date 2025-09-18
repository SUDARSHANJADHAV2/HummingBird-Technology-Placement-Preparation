import java.util.ArrayList;

public class ArrayLists {
    public static void main(String args[]) {
        ArrayList<Integer> al = new ArrayList<>();
        System.out.println(al.size());
        al.add(10);
        al.add(15);
        System.out.println(al.size());
        System.out.println(al.get(1));
        al.clear();
        System.out.println(al.size());
        al.add(null);
        al.add(null);
        System.out.println(al.size());
        al.add(5);
        System.out.println(al.get(2));
    }
}
