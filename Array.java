public class Array {
    public static void main(String args[]) {
        int[] MathMarks = { 90, 93, 72, 82 };
        int ScienceMarks[] = { 62, 73, 82, 91 };
        int englishMarks[] = new int[] { 82, 72, 62, 92 };
        int HistoryMarks[] = new int[4];
        for (int i = 0; i < MathMarks.length; i++) {
            System.out.println("Math Marks: " + MathMarks[i]);
        }
        for (int i = 0; i < ScienceMarks.length; i++) {
            System.out.println("Science Marks: " + ScienceMarks[i]);
        }
        for (int i = 0; i < englishMarks.length; i++) {
            System.

                    out.println("English Marks: " + englishMarks[i]);
        }
        for (int i = 0; i < HistoryMarks.length; i++) {
            System.out.println("History Marks: " + HistoryMarks[i]);
        }
    }
}
