package collections;
import java.util.HashMap;
import java.util.Set;
import java.util.Iterator;
import java.util.Map;


public class HashMapDemo {
	
	public static void main(String[] args) {
		
		HashMap map=new HashMap();
		
		map.put(101, "deepak");
		map.put(102, "amit");
		map.put(103, "rahul");
		
		System.out.println(map); // {101=deepak, 102=amit, 103=rahul}
		
		Set set=map.entrySet();
//		System.out.println(set); // [101=deepak, 102=amit, 103=rahul]
		
//		Iterator itr=set.iterator();
//		while(itr.hasNext()) {
//			System.out.println(itr.next());
//		}
//		101=deepak
//		102=amit
//		103=rahul

		
		
		// Retrieving keys and values individually
		// this is older way
		Iterator itr=set.iterator();
		while(itr.hasNext()) {
			Map.Entry entry=(Map.Entry)itr.next(); // next() method returns object
			// object type casted to Map.Entry
			System.out.println(entry.getKey()+"->"+entry.getValue());
		}
		
		// using EntrySet for this
		
		
	}

}
