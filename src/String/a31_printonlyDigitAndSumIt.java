package String;

public class a31_printonlyDigitAndSumIt {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 String s="1shet35jhja8";
 int count=0;
 String d="";
 int sum=0;
 for(int i=0; i<s.length();i++)
 {
	 char c=s.charAt(i);
	 
	 if(Character.isDigit(c))
	 {
        d=d+c;
		 count++;
		 sum=sum+ Character.getNumericValue(c);
	 }
 }
 System.out.println("Count of digit is "+count);
 System.out.println(d);
 System.out.println(sum);
 

	}

}
