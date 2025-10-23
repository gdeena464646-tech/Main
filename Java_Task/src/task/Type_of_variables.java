package task;

import java.util.Scanner;

public class Type_of_variables {
	
	//public static void main(String[] args) {
	
	int myInt = 42;          // Integer value
    double myDouble = 3.14;  // Double (floating-point) value
    char myChar = 'A';       // Character value
    boolean myBool = true;   // Boolean value

   /*  Print their values
    System.out.println("Integer value: " + myInt);
    System.out.println("Double value: " + myDouble);
    System.out.println("Character value: " + myChar);
    System.out.println("Boolean value: " + myBool);*/

    //Circle area
    double a=5.5;
    double b=3.14;
    double area =3.14*a*a;
     //System.out.println(area);
    
	
	//Write a program to swap two numbers using a temporary variable.
	public static void main(String[] args) {
        int a = 10;  // first number
        int b = 20;  // second number

        System.out.println("Before swapping:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);

        // swapping using a temporary variable
        int temp = a;  
        a = b;         
        b = temp;      

        System.out.println("\nAfter swapping:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);
    }
	public class CircleArea {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        // input radius
	       // System.out.print("Enter the radius of the circle: ");
	        double radius = sc.nextDouble();

	        // formula: area = π × r × r
	        double area = Math.PI * radius * radius;

//	         output result
//	        System.out.println("The area of the circle is: " + area);

	        sc.close();
	    }
	}
	
	public class SimpleInterest {
	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        // input values
	        System.out.print("Enter Principal Amount: ");
	        double principal = sc.nextDouble();

	        System.out.print("Enter Rate of Interest: ");
	        double rate = sc.nextDouble();

	        System.out.print("Enter Time (in years): ");
	        double time = sc.nextDouble();

	        // formula: SI = (P × R × T) / 100
	        double simpleInterest = (principal * rate * time) / 100;

	        // output result
	        System.out.println("Simple Interest = " + simpleInterest);

	        sc.close();
	}
	    
}
}