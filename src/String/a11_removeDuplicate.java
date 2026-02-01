package String;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class a11_removeDuplicate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="Rutuja";
		
		Set<Character> set= new LinkedHashSet<>();
		
		
		for(char s3:s.toCharArray())
		{
			set.add(s3);
		}
		
		System.out.println(set);
	}

}
