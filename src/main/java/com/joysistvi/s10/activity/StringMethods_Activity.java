package com.joysistvi.s10.activity;
import java.util.Arrays;

public class StringMethods_Activity {

    public static void main(String[] args) {

        // ref
        String message = "Learning Java string methods is practical";

        // 1. contains(): Checks if "Java" appears anywhere inside the string (case-sensitive).
        boolean hasJava = message.contains("Java");
        System.out.println("contains(): " + hasJava);

        // 2. endsWith(): Checks if the string ends with the exact suffix "practical".
        boolean endsWithPractical = message.endsWith("practical");
        System.out.println("endsWith(): " + endsWithPractical);

        // 3. startsWith(): Checks if the string begins with the prefix "Learning".
        boolean startsWithLearning = message.startsWith("Learning");
        System.out.println("startsWith(): " + startsWithLearning);

        // 4. indexOf(): Returns the zero-based index where "methods" first starts (or -1 if absent).
        int methodsIndex = message.indexOf("methods");
        System.out.println("indexOf(): " + methodsIndex);

        // 5. trim(): Strips leading and trailing spaces/whitespace while keeping inner spaces intact.
        String paddedText = "   Clean spacing around text   ";
        String trimmedText = paddedText.trim();
        System.out.println("trim():" + trimmedText);

        // 6. replace(): Replaces every occurrence of "practical" with "essential".
        String updatedMessage = message.replace("practical", "essential");
        System.out.println("replace(): " + updatedMessage);

        // 7. toCharArray(): Converts "Java" into a char[] preserving original character order.
        char[] letters = "Java".toCharArray();
        for(int x = 0; x < letters.length; x++){
            System.out.print(letters[x]);
        }
        System.out.println("");
        System.out.println("toCharArray(): " + Arrays.toString(letters));

        // 8. String.valueOf(): Converts a double value into a String representation.
        double version = 21.0;
        String versionText = String.valueOf(version);
        System.out.println("valueOf(): " + versionText);
    }

}
