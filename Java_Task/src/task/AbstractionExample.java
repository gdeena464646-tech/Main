package task;

abstract class Vehicle {
    abstract void move();
    void start() {
        System.out.println("Vehicle is starting...");
    }
}

class Bicycle extends Vehicle {
    void move() {
    	System.out.println("abcd.....");
    }
}

class bus extends Vehicle {
    @Override
    void move() {
        System.out.println("The bus moves by engine power.");
    }
}

public class AbstractionExample {
    public static void main(String[] args) {
      Vehicle obj= new Bicycle();
      obj.move();
      
      Vehicle obj1 = new bus();
      obj1.move();
    		  
    }
}


		