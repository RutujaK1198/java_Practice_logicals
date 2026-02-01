package String;

import java.util.Arrays;

public class a22_synonymsChar2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s = "aaradhya";
        String r = "rahadaya";
        
        //step 1: Check length
        if(s.length()!=r.length())
        {
        	System.out.println("Not synonyms chars");
        	
        }
		
        //step 2 : convert to char array
        char[] arr1=s.toCharArray();
        char [] arr2=r.toCharArray();
        
        //step 3: sort both arrays
        Arrays.sort(arr1);
        Arrays.sort(arr2);
        
        //step 3: compare
        if(Arrays.equals(arr1, arr2))
        {
        	System.out.println("Synonyms chars");
        }
        else
        {
        	System.out.println("Not Synonyms chars");
        }
        
	}

}
