package arrays;

import java.util.Arrays;
import java.util.Collections;

public class a2_2nd3rdLargestUsingSort {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Integer a[]= {1,6,8,10,11,27,61};

Arrays.sort(a,Collections.reverseOrder());

System.out.println("2nd highest "+a[1]);
System.out.println("3rd highest "+a[2]);
	}

}
