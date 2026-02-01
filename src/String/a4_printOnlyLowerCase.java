package String;

public class a4_printOnlyLowerCase {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="InfoSys LimiTed Pune";
		int count=0;
		for(int i=0; i<s.length();i++)
		{
			char c=s.charAt(i);
			
			if(Character.isLowerCase(c))
			{
				System.out.print(c+" ");
				count++;
			}
		}
		System.out.println();
		System.out.println("Count of lower case "+count);
	}

}
