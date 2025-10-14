package collection;

public class Dummy {

	public static void main(String[] args) {
    int a=10;
    int b=0;
    try {
       
    int c=a/b;//Error throw
    }
    catch (Exception e) {
    System.out.println("error");	
    }
    
   // System.out.println(c);
    System.out.println("program end");
	}

}
