package collection;

import java.util.ArrayList;

public class Java_list {	

	public static void main(String[] args) {
		ArrayList<String> dist = new ArrayList<>();
		dist.add("Chennai");
		dist.add("Coimbatore");
		dist.add("Madurai");
		dist.add("Tiruchirappalli");
		dist.add("Salem");
		dist.add("Erode");
		dist.add("Thanjavur");
		dist.add("Vellore");
		
		
		
		System.out.println(dist);
		System.out.println(dist.size());
		dist.remove(5);
		System.out.println(dist.size());
		dist.set(3, "kerala");
        System.out.println(dist);
        
       for (String name : dist) {
        	System.out.println(name);
        	
        	
        }     	
	} 

}
