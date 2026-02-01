package String;

public class a5_printOnlyDigits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
  String s="Dolby 200 decimal";
  
  for( int i=0; i<s.length();i++)
  {
	  char c=s.charAt(i);
	  
	  if(Character.isDigit(c))
	  {
		  System.out.println(c);
	  }
  }
	}

}
