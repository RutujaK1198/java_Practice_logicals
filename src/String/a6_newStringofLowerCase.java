package String;

public class a6_newStringofLowerCase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="InfoSys LimiTed Pune";
		String sn="";
		
		for(int i=0; i<s.length();i++)
		{
			char c=s.charAt(i);
			if(Character.isLowerCase(c))
			{
				sn=sn+" "+c;
			}
			
		}
		System.out.println(sn);
		
	}

}
