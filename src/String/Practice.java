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
		String s="aaradhya";
        String r="rahadaya";
        
        if(s.length()!=r.length())
        {
            System.out.println("Not symatic");
        }
        
       char arr1[]=s.toCharArray();
       char arr2[]=r.toCharArray();
       
       Arrays.sort(arr1);
       Arrays.sort(arr2);
       
       if(arr1.equals(arr2))
       {
         System.out.println("symatic");   
       }
       else
       {
           System.out.println("Asymatic");   
       }
   	 }
		}


