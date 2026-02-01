package String;

public class a10_vowel {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="Rutuja Kulkarni";
		int count=0;
		
		for(int i=0; i<s.length();i++)
		{
			char c=s.charAt(i);
			if(c=='a' || c=='i' || c=='e' || c=='o' || c=='u')
			{
				System.out.println("Vowel found is "+c);
				count++;
			}
		}
		System.out.println("Total vowels are "+count);

	}

}
