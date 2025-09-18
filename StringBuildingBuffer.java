public class StringBuildingBuffer {
    public static void main(String args[]) {
        StringBuffer sb = new StringBuffer("Sudarshan");
        System.out.println("Capacity of StringBuffer: " + sb.capacity());

        sb.append(" Hello");
        System.out.println("StringBuffer after append: " + sb);
        System.out.println("Length of StringBuffer: " + sb.length());
        System.out.println("Capacity of StringBuffer: " + sb.capacity());
    }
}
