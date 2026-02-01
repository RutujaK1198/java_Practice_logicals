package arrays;

import java.util.HashSet;
import java.util.Set;

public class a19_removeDuplicate {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a[]= {1,23,5,6,2,2,1};
		
		Set<Integer> set= new HashSet<>();
		for(int num:a)
		{
			set.add(num);
		}
		
		System.out.println(set);
	}

}
