package Leetcode;
import java.util.*;

// map.putIfAbsent() - imp function

public class GroupAnagrams_LC49 {
	
	public List<List<String>> groupAnagrams(String[] strs) {

        // how can we efficiently identify if two strings are anagrams
        // on sorting, they produce same result i.e. ate=aet, eat=aet, tea=aet

        //hence
        // initializing a map to map <string , its anagrams>
        HashMap<String, ArrayList<String>> map=new HashMap<>();

        // strs = ["eat","tea","tan","ate","nat","bat"]
        for(String str:strs){
            // eat
            char[] chars=str.toCharArray(); //['e','a','t']
            Arrays.sort(chars); // ['a','e','t']
            String key=new String(chars); // key="aet"
            map.putIfAbsent(key, new ArrayList<>()); // map <aet, []>
            map.get(key).add(str); // map <aet,[eat]>
        }

        // map.values are also ArrayLists
        return new ArrayList<>(map.values());
    }

}
