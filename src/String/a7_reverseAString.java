package String;

public class a7_reverseAString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 String s="Cognizant";
 String rev="";
// for (int i=0; i<s.length(); i++)
// {
//	 char c=s.charAt(i);
//	 rev=c+rev;
// }
 
 //using char array
 char a[]=s.toCharArray();
 
 for(int i=0; i<s.length();i++)
 {
	 rev=a[i]+rev;
 }
 
 System.out.println(rev);
	}
	

}
