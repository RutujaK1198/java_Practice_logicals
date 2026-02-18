package String;

public class a8_duplicateChars {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
  String s="rutuja kulkarni";
   int count=0;
   
//   char []c= s.toCharArray();
//   
//   for(int i=0; i<c.length;i++ )
//   { 
//	   for (int j=i+1; j<c.length; j++)
//	   {
//		   if(c[i]==c[j])
//		   {
//			   System.out.println("Duplicate character in string are  "+c[j]);
//			   count++;
//		   }
//	   }
//   }
   
   for(int i=0; i<s.length();i++)
   { 
	   char c[]=s.toCharArray();
	   
	   for(int j=i+1; j<s.length();j++)
	   {
		   if(c[i]==c[j])
		   {
			   System.out.println(c[j]);
			   count++;
		   }	  
	   }
   }
   System.out.println("Duplicate character count "+count);
       
  
  
	}

}
