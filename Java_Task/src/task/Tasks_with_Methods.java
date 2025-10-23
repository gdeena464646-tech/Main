package task;

public class Tasks_with_Methods {

	// 1. Greeting Method
    public static void greeting() {
        System.out.println("Hello! Welcome to Java Programming.");
    }

    // 2. Sum Method
    public static int sum(int a, int b) {
        return a + b;
    }

    // 3. Max Method
    public static int max(int a, int b) {
        return (a > b) ? a : b;
    }

    // 4. Palindrome Checker (for number)
    public static boolean isPalindrome(int num) {
        int original = num;
        int reversed = 0;
        while (num > 0) {
            int digit = num % 10;
            reversed = reversed * 10 + digit;
            num /= 10;
        }
        return original == reversed;
    }

    // 5. Factorial Method
    public static long factorial(int n) {
        long fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }

    // 6. Circle Area Method
    public static double circleArea(double radius) {
        return Math.PI * radius * radius;
    }

    // 7. Even or Odd Method
    public static boolean isEven(int num) {
        return num % 2 == 0;
    }

    // 8. Prime Method
    public static boolean isPrime(int num) {
        if (num <= 1) return false;
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) return false;
        }
        return true;
    }

    // 9. Swap Method
    public static void swap(int a, int b) {
        System.out.println("Before Swap: a = " + a + ", b = " + b);
        int temp = a;
        a = b;
        b = temp;
        System.out.println("After Swap: a = " + a + ", b = " + b);
    }

    // 10. Reverse String Method
    public static String reverseString(String str) {
        String reversed = "";
        for (int i = str.length() - 1; i >= 0; i--) {
            reversed += str.charAt(i);
        }
        return reversed;
    }

    // Main method to test all tasks
    public static void main(String[] args) {

        // 1
        greeting();

        // 2
        System.out.println("Sum of 10 and 20: " + sum(10, 20));

        // 3
        System.out.println("Max of 15 and 25: " + max(15, 25));

        // 4
        System.out.println("Is 121 palindrome? " + isPalindrome(121));
        System.out.println("Is 123 palindrome? " + isPalindrome(123));

        // 5
        System.out.println("Factorial of 5: " + factorial(5));

        // 6
        System.out.println("Area of circle with radius 7: " + circleArea(7));

        // 7
        System.out.println("Is 10 even? " + isEven(10));
        System.out.println("Is 7 even? " + isEven(7));

        // 8
        System.out.println("Is 17 prime? " + isPrime(17));
        System.out.println("Is 20 prime? " + isPrime(20));

        // 9
        swap(5, 10);

        // 10
        System.out.println("Reverse of 'Java': " + reverseString("Java"));
    }
}
