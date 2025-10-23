package task;

public class STRINGS_ARRAY {
	
public static void main(String[] args) {
        
        // 1. Count Characters in a String
        String str1 = "Hello World";
        System.out.println("1. Character count: " + str1.length());

        // 2. Check if a String is Empty
        String str2 = "";
        System.out.println("2. Is string empty? " + str2.isEmpty());

        // 3. Convert String to Uppercase
        String str3 = "java";
        System.out.println("3. Uppercase: " + str3.toUpperCase());

        // 4. Convert String to Lowercase
        String str4 = "HELLO";
        System.out.println("4. Lowercase: " + str4.toLowerCase());

        // 5. Concatenate Two Strings
        String str5a = "Hello ";
        String str5b = "Java";
        System.out.println("5. Concatenated: " + str5a.concat(str5b));

        // 6. Find the Length of a String
        String str6 = "Programming";
        System.out.println("6. String length: " + str6.length());

        // 7. Check if a String Contains a Substring
        String str7 = "Hello World";
        System.out.println("7. Contains 'World'? " + str7.contains("World"));

        // 8. Replace Characters in a String
        String str8 = "banana";
        System.out.println("8. Replace a with o: " + str8.replace('a', 'o'));

        // 9. Check if Two Strings are Equal
        String str9a = "Java";
        String str9b = "java";
        System.out.println("9. Strings equal? " + str9a.equals(str9b));
        System.out.println("   Strings equal (ignore case)? " + str9a.equalsIgnoreCase(str9b));

        // 10. Reverse an Array
        int[] arr10 = {1, 2, 3, 4, 5};
        System.out.print("10. Reversed array: ");
        for (int i = arr10.length - 1; i >= 0; i--) {
            System.out.print(arr10[i] + " ");
        }
        System.out.println();

        // 11. Find the Sum of Array Elements
        int[] arr11 = {10, 20, 30, 40};
        int sum = 0;
        for (int n : arr11) sum += n;
        System.out.println("11. Sum of array elements: " + sum);

        // 12. Find the Minimum Element in an Array
        int[] arr12 = {5, 2, 9, 1, 7};
        int min = arr12[0];
        for (int n : arr12) if (n < min) min = n;
        System.out.println("12. Minimum element: " + min);

        // 13. Find the Maximum Element in an Array
        int[] arr13 = {5, 2, 9, 1, 7};
        int max = arr13[0];
        for (int n : arr13) if (n > max) max = n;
        System.out.println("13. Maximum element: " + max);

        // 14. Check if an Array Contains a Specific Value
        int[] arr14 = {3, 6, 9, 12};
        int target = 9;
        boolean found = false;
        for (int n : arr14) {
            if (n == target) {
                found = true;
                break;
            }
        }
        System.out.println("14. Array contains " + target + "? " + found);

        // 15. Sort an Array in Ascending Order
        int[] arr15 = {9, 3, 7, 1, 5};
        java.util.Arrays.sort(arr15);
        System.out.print("15. Sorted array: ");
        for (int n : arr15) System.out.print(n + " ");
    }
}


