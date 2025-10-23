package task;

public class CONTROL_STATEMENTS {//if Statement
	public class AllInOneExample {

	    // ---------- CONDITIONAL STATEMENTS ----------
	    static void ifStatement() {
	        int num = 10;
	        if (num > 0) {
	            System.out.println("[if] " + num + " is positive.");
	        }
	    }

	    static void ifElseStatement() {
	        int num = -5;
	        if (num >= 0) {
	            System.out.println("[if-else] " + num + " is positive.");
	        } else {
	            System.out.println("[if-else] " + num + " is negative.");
	        }
	    }

	    static void nestedIfStatement() {
	        int num = 0;
	        if (num >= 0) {
	            if (num == 0) {
	                System.out.println("[nested if] The number is zero.");
	            } else {
	                System.out.println("[nested if] " + num + " is positive.");
	            }
	        } else {
	            System.out.println("[nested if] " + num + " is negative.");
	        }
	    }

	    static void switchStatement() {
	        int day = 3; // Example: Wednesday
	        System.out.print("[switch] Day " + day + " = ");
	        switch (day) {
	            case 1: System.out.println("Monday"); break;
	            case 2: System.out.println("Tuesday"); break;
	            case 3: System.out.println("Wednesday"); break;
	            case 4: System.out.println("Thursday"); break;
	            case 5: System.out.println("Friday"); break;
	            case 6: System.out.println("Saturday"); break;
	            case 7: System.out.println("Sunday"); break;
	            default: System.out.println("Invalid day number!");
	        }
	    }

	    // ---------- LOOPS ----------
	    static void whileLoop() {
	        int i = 1;
	        System.out.println("[while loop]");
	        while (i <= 5) {
	            System.out.println(i);
	            i++;
	        }
	    }

	    static void doWhileLoop() {
	        int i = 1;
	        System.out.println("[do-while loop]");
	        do {
	            System.out.println(i);
	            i++;
	        } while (i <= 5);
	    }

	    static void forLoop() {
	        System.out.println("[for loop]");
	        for (int i = 1; i <= 5; i++) {
	            System.out.println(i);
	        }
	    }

	    static void enhancedForLoop() {
	        int[] numbers = {10, 20, 30, 40, 50};
	        System.out.println("[enhanced for loop]");
	        for (int num : numbers) {
	            System.out.println(num);
	        }
	    }

	    // ---------- JUMP STATEMENTS ----------
	    static void breakExample() {
	        System.out.println("[break example]");
	        for (int i = 1; i <= 10; i++) {
	            if (i == 5) {
	                break;
	            }
	            System.out.println(i);
	        }
	    }

	    static void continueExample() {
	        System.out.println("[continue example]");
	        for (int i = 1; i <= 10; i++) {
	            if (i == 5) {
	                continue;
	            }
	            System.out.println(i);
	        }
	    }

	    static String returnExample(int num) {
	        if (num > 0) {
	            return "[return] Positive";
	        } else if (num < 0) {
	            return "[return] Negative";
	        } else {
	            return "[return] Zero";
	        }
	    }

	    static void allJumpStatements() {
	        System.out.println("[all jump statements]");
	        for (int i = 1; i <= 10; i++) {
	            if (i == 3) {
	                continue; // skip 3
	            }
	            if (i == 7) {
	                break; // stop loop
	            }
	            if (i == 5) {
	                System.out.println("Number is 5, exiting method...");
	                return; // exit method
	            }
	            System.out.println(i);
	        }
	    }

	    // ---------- MAIN ----------
	    public static void main(String[] args) {

	        // Conditional statements
	        ifStatement();
	        ifElseStatement();
	        nestedIfStatement();
	        switchStatement();

	        // Loops
	        whileLoop();
	        doWhileLoop();
	        forLoop();
	        enhancedForLoop();

	        // Jump statements
	        breakExample();
	        continueExample();
	        System.out.println(returnExample(10));
	        System.out.println(returnExample(-5));
	        System.out.println(returnExample(0));
	        allJumpStatements();
	    }
	}
}
