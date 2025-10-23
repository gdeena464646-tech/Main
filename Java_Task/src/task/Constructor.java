package task;

public class Constructor {
	// File: ConstructorsDemo.java
	
	    public static void main(String[] args) {
	        System.out.println("=== Default Constructors ===");
	        Book book1 = new Book();
	        book1.displayDetails();

	        Car car1 = new Car();
	        car1.displayDetails();

	        System.out.println("\n=== Parameterized Constructors ===");
	        Student student1 = new Student("Arun", 101, "A");
	        student1.displayDetails();

	        Employee emp1 = new Employee("Priya", "Manager", 55000.0);
	        emp1.displayDetails();

	        System.out.println("\n=== Constructor Overloading ===");
	        Rectangle rect1 = new Rectangle();  // Default constructor
	        Rectangle rect2 = new Rectangle(5, 10);  // Parameterized constructor
	        System.out.println("Area (Default Constructor): " + rect1.calculateArea());
	        System.out.println("Area (Parameterized Constructor): " + rect2.calculateArea());

	        Person person1 = new Person();  // Default constructor
	        Person person2 = new Person("Kavya", 25);  // Parameterized constructor
	        System.out.println("\nPerson 1 Details:");
	        person1.displayDetails();
	        System.out.println("Person 2 Details:");
	        person2.displayDetails();
	    }
	}

	// =====================
	// Default Constructor Classes
	// =====================
	class Book {
	    String title;
	    String author;
	    double price;

	    Book() {
	        title = "Unknown";
	        author = "Unknown";
	        price = 0.0;
	    }

	    void displayDetails() {
	        System.out.println("Book Title: " + title);
	        System.out.println("Author: " + author);
	        System.out.println("Price: " + price);
	    }
	}

	class Car {
	    String make;
	    String model;
	    int year;

	    Car() {
	        make = "Unknown";
	        model = "Unknown";
	        year = 0;
	    }

	    void displayDetails() {
	        System.out.println("Car Make: " + make);
	        System.out.println("Model: " + model);
	        System.out.println("Year: " + year);
	    }
	}

	// =====================
	// Parameterized Constructor Classes
	// =====================
	class Student {
	    String name;
	    int rollNumber;
	    String grade;

	    Student(String n, int r, String g) {
	        name = n;
	        rollNumber = r;
	        grade = g;
	    }

	    void displayDetails() {
	        System.out.println("Student Name: " + name);
	        System.out.println("Roll Number: " + rollNumber);
	        System.out.println("Grade: " + grade);
	    }
	}

	class Employee {
	    String name;
	    String position;
	    double salary;

	    Employee(String n, String p, double s) {
	        name = n;
	        position = p;
	        salary = s;
	    }

	    void displayDetails() {
	        System.out.println("Employee Name: " + name);
	        System.out.println("Position: " + position);
	        System.out.println("Salary: " + salary);
	    }
	}

	// =====================
	// Constructor Overloading Classes
	// =====================
	class Rectangle {
	    int length;
	    int width;

	    Rectangle() {
	        length = 1;
	        width = 1;
	    }

	    Rectangle(int l, int w) {
	        length = l;
	        width = w;
	    }

	    int calculateArea() {
	        return length * width;
	    }
	}

	class Person {
	    String name;
	    int age;

	    Person() {
	        name = "Unknown";
	        age = 0;
	    }

	    Person(String n, int a) {
	        name = n;
	        age = a;
	    }

	    void displayDetails() {
	        System.out.println("Name: " + name);
	        System.out.println("Age: " + age);
	    }
	}



