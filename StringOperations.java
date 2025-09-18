public class StringOperations {
    public static void main(String args[]) {
        String name = "Sudarshan";
        String surname = "Jadhav";

        String fullName = name + " " + surname;
        System.out.println("Full Name: " + fullName);

        int strlength = fullName.length();
        System.out.println("Length of Full Name: " + strlength);

        String upperCaseName = fullName.toUpperCase();
        System.out.println("Full Name in Upper Case: " + upperCaseName);

        String lowerCaseName = fullName.toLowerCase();
        System.out.println("Full Name in Lower Case: " + lowerCaseName);

        char AplhabetAtPosition = fullName.charAt(2);
        System.out.println("Character at Postion 2 : " + AplhabetAtPosition);

        String substring = fullName.substring(9);
        System.out.println("Substring from Position 2: " + substring);

        String substring2 = fullName.substring(0, 9);
        System.out.println("Substring from Position 0 to 9: " + substring2);

        String replacedString = fullName.replace("Sudarshan", "Sudha");
        System.out.println("Replaced String: " + replacedString);

        String trimmedString = fullName.trim();
        System.out.println("Trimmed String: " + trimmedString);

        String greeting1 = "Hello";
        String greeting2 = "Hello";
        String greeting3 = "hello";
        System.out.println("greeting1 == greeting2: " + (greeting1 == greeting2)); // true, same reference
        System.out.println("greeting1 == greeting3: " + (greeting1 == greeting3)); // false, different reference
        System.out.println("greeting1.equals(greeting2): " + greeting1.equals(greeting2)); // true, same content
        System.out.println("greeting1.equals(greeting3): " + greeting1.equals(greeting3)); // false, different content
        System.out.println("greeting1.equalsIgnoreCase(greeting3): " + greeting1.equals(greeting3)); // true, same //
                                                                                                     // content//
                                                                                                     // ignoring case

        String s1 = "Apple";
        String s2 = "Banana";
        String s3 = "Apple";

        System.out.println(s1.compareTo(s2)); // Negative (Apple < Banana)
        System.out.println(s2.compareTo(s1)); // Positive (Banana > Apple)
        System.out.println(s1.compareTo(s3)); // 0 (equal)

    }
}
