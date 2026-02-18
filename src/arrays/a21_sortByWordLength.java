package arrays;

import java.util.Arrays;
import java.util.Comparator;

public class a21_sortByWordLength {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String[] y= {"zbc", "Karan", "Maharastra", "zp"};
		
		Arrays.sort(y, Comparator.comparingInt(String::length));
		
		System.out.println(Arrays.toString(y));
	}

}
