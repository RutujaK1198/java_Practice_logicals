package String;

public class a92_letterOccurance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="Rutuja Satish Kulkarni";
		s.toLowerCase();
		
		
		
		for(int i=0; i<s.length();i++)
		{
			int count=0;

			for(int j=0; j<s.length();j++)
			{
				if(s.charAt(i)==s.charAt(j))
				{
					count++;
				}
				
			}
			System.out.println(s.charAt(i)+" ="+count);
		}
	}

}

