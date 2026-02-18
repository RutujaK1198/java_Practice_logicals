package String;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

public class Practice {

	public static void main(String[] args) {
		String a="aaaabbbccd";
		
		Map<Character,Integer> map= new LinkedHashMap<>();
		
			for(int i=0; i<a.length(); i++)
			{
				map.put(a.charAt(i),map.getOrDefault(a.charAt(i), 0)+1);
			}
			
			map.forEach((key,value)-> System.out.print(key+""+value));
   	 }
		}


