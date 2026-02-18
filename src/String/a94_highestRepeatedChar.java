package String;

import java.util.HashMap;
import java.util.Map;

public class a94_highestRepeatedChar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String a = "KaranBhoyarB";

		Map<Character, Integer> map = new HashMap<>();

		for (int i = 0; i < a.length(); i++) {

		    char c1 = a.charAt(i);
		    int count = 0;

		    for (int j = 0; j < a.length(); j++) {
		        char c2 = a.charAt(j);

		        if (c1 == c2) {
		            count++;
		        }
		    }

		    map.put(c1, count);
		}
		
		System.out.println(map);
		
		char maxChar = 0;
		int maxCount = 0;

		for (Map.Entry<Character, Integer> entry : map.entrySet()) {
		    if (entry.getValue() > maxCount) {
		        maxCount = entry.getValue();
		        maxChar = entry.getKey();
		    }
		}

		System.out.println("Highest repeated character: " + maxChar +
		                   " with count: " + maxCount);
	}

}
