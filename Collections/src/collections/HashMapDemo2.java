package collections;
import java.util.*;

public class HashMapDemo2 {
	
	public static void main(String[] args) {
		
		HashMap<Integer, String> hm=new HashMap<>();
		hm.put(101, "apple");
		hm.put(102, "banana");
		hm.put(103, "mango");
		hm.put(104, "grapes");
		hm.put(103, "orange"); // replaces mango with orange. no duplicate keys
		hm.put(null, "peach");
		hm.put(null, null); // replaces peach with null
		
		System.out.println(hm);
        // {null=peach, 101=apple, 102=banana, 103=orange, 104=grapes}
		
		// for each entry in map's entry set
		for(Map.Entry me:hm.entrySet()) {
			System.out.println(me.getKey()+"->"+me.getValue());
		}
		
		
	}

}
