package String;

import java.util.HashMap;
import java.util.Map;

public class a90_OccuranceOfEachLetter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String a="a quick brown fox jumps over the lazy dog";
a.toLowerCase();


HashMap <Character, Integer> map= new HashMap<>();

for(char ch:a.toCharArray())
{
	if(ch !=' ')  //ignore space
	{ 
		map.put(ch, map.getOrDefault(ch, 0)+1);
	}
}

for(Map.Entry<Character, Integer> entry:map.entrySet()) //entry set gives one by one value
{
	System.out.println(entry.getKey()+" ="+entry.getValue());
}
	}

}
