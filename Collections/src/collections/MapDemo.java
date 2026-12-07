package collections; 
import java.util.Map;
import java.util.HashMap;

public class MapDemo {
	
	public static void main(String[] args) {
		
		Map map=new HashMap();
		map.put(101, "deepak");
		map.put(102, "amit");
		map.put(103, "rahul");
		
		// map.clear()
		// map.containsKey(105) false
		// map.containsValue("amit") true
		System.out.println(map); // {101=deepak, 102=amit, 103=rahul}
		
		
		
	}

}
