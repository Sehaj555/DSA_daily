package collections;
import java.util.TreeMap;

public class TreeMapDemo {
	
	public static void main(String[] args) {
		
		TreeMap map=new TreeMap();
		
		map.put(106, "apple");
		map.put(103,  "mango");
		map.put(107,  "banana");
		map.put(102, "grapes");
		map.put(108, "peach");
		map.put(101, "orange");   
		
//		map.put("apple", 106);
//		map.put("mango", 103);
//		map.put("banana", 107);
//		map.put("grapes", 102);
//		map.put("peach", 108);
//		map.put("orange", 101);  // {apple=106, banana=107, grapes=102, mango=103, orange=101, peach=108}

		System.out.println(map);
		
		// ceiingEntry() -> if key is present => it returns the key and value
		//               -> if key is not present => returns the nearest greater key and its value
		System.out.println(map.ceilingEntry(104)); //106=apple
		System.out.println(map.ceilingEntry(103)); // 103=mango
		System.out.println(map.ceilingEntry(110)); //null
		
		System.out.println(map.ceilingKey(102)); // provides only key in same way
		
		System.out.println(map.containsKey(104)); // false
		// similarly for map.containsValue()
		// then we have entrySet()
		// then there is equals()
		System.out.println(map.firstEntry());
		System.out.println(map.floorEntry(103)); // lower than or equals to
		System.out.println(map.firstKey());
		System.out.println(map.get(103));// returns value for 103 key
		// if no value present hence returns null
		
		System.out.println(map.higherEntry(103)); // returns value immediately greater than 103
		// 106=apple (here)  // null if there is no such key
		
		System.out.println(map.keySet()); //[101, 102, 103, 106, 107, 108]
		
		System.out.println(map.pollFirstEntry());
		System.out.println(map); //{102=grapes, 103=mango, 106=apple, 107=banana, 108=peach}
		
		map.remove(102);
		System.out.println(map); //{103=mango, 106=apple, 107=banana, 108=peach}
		
		System.out.println(map.subMap(102, 107)); //{103=mango, 106=apple}
	}

}
