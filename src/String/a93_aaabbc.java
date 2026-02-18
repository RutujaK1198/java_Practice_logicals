package String;

import java.util.HashMap;
import java.util.LinkedHashMap;

public class a93_aaabbc {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String a="a4b3c2d1";
		//expected output = aaaabbbccd
		a.toLowerCase();


		for(int i=0; i<a.length(); i++)
		{
			if(Character.isAlphabetic(a.charAt(i)))
			{
				System.out.print(a.charAt(i));
			}
			else
			{
			int x=	Character.getNumericValue(a.charAt(i));
			for(int j=1; j<x; j++)
			{
				System.out.print(a.charAt(i-1));
			}
			}	
		}
		

}}
