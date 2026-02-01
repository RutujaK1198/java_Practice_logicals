package String;

public class a12_removeDuplicateWithoutCollection {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 String s="Rutuja";
 String r="";
 
 for(int i=0; i<s.length(); i++)
 {
	 if(r.indexOf(s.charAt(i))==-1)
	 {
		 r=r+s.charAt(i);
	 }
 }
 
 System.out.println(r+ " ");
	}

}
