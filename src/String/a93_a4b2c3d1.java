package String;

import java.util.HashMap;
import java.util.LinkedHashMap;

public class a93_a4b2c3d1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String a="aaaabbbccd";
		//expected output = a4b3c2d1
		a.toLowerCase();


		HashMap <Character, Integer> map= new LinkedHashMap<>();

		

		for(int i=0; i<a.length();i++)
		{
			 //ignore space
			{ 
				map.put(a.charAt(i), map.getOrDefault(a.charAt(i), 0)+1);
			}
		}

		map.forEach((key, value) -> System.out.print(key + "" + value));
	}

}
