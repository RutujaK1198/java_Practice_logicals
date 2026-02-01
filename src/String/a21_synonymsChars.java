package String;
import java.util.HashMap;


public class a21_synonymsChars {
public static void main(String[] args) {

	        String s = "aaradhya";
	        String r = "rahadaya";

	        HashMap<Character, Integer> map = new HashMap<>();

	        // Count characters of r
	        for (char c : r.toCharArray()) {
	            map.put(c, map.getOrDefault(c, 0) + 1);
	        }

	        // Check characters of s
	        for (char c : s.toCharArray()) {
	            if (!map.containsKey(c) || map.get(c) == 0) {
	                System.out.println("Not all characters are present");
	                return;
	            }
	            map.put(c, map.get(c) - 1);
	        }

	        System.out.println("All characters of s are present in r");
	    }
	    }
	



