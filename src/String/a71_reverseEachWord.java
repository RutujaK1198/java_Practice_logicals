package String;

public class a71_reverseEachWord {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String s="capgeminini pune";
	String revString="";
	String words[]=s.split(" ");
	
	for(String w:words)
	{
		String revWord="";
		for(int i=w.length()-1; i>=0;i--)
		{
			revWord= revWord+w.charAt(i);
		}
		revString=revString+revWord+" ";
	}
	
	System.out.println(revString);
	}

}
