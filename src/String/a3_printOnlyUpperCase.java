package String;

public class a3_printOnlyUpperCase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="InfoSys LimiTed Pune";
		int count=0;
		for(int i=0;i<s.length(); i++)
		{
			char c=s.charAt(i);
			
			if(Character.isUpperCase(c))
			{
				System.out.println(c);
				count++;
			}
		}
		System.out.println("Count of upper case "+count);

	}

}
