package collection;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class Hash_Map {
	
	public static void main(String[] args) {
		HashMap<Integer, String> hm = new HashMap<Integer, String>();
		
		hm.put(1, "Apple");
		hm.put(2, "Orange");
		hm.put(3, "Grape");
		hm.put(4, "Banana");
		hm.put(5, "Mango");
		System.out.println(hm);
		hm.entrySet();
		System.out.println(hm.entrySet());
		System.out.println(hm.get(hm));
		for(Integer a:hm.keySet()) {
			System.out.println(hm.get(a));
		}
		for(String b:hm.values()) {
			System.out.println(hm.get(b));
		}
		for(Map.Entry<Integer, String> entry : hm.entrySet() ) {
//			System.out.println(entry.getKey());
//			System.out.println(entry.getValue());
		    System.out.println("key:"+entry.getKey() + " Values: " + entry.getValue()) ;
		
		
//		for (Entry<Integer, String> entry :hm.entrySet()) {
//            System.out.println(entry.getKey() + " => " + entry.getValue());
            }
	
		
	}
	
	
        
        

}
