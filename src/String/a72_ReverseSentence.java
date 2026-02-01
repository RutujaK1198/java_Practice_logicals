package String;

public class a72_ReverseSentence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String s="I am an automation tester";
String result="";
String words="";


for(int i=s.length()-1; i>=0; i--)
{
	if(s.charAt(i)!=' ')
	{
		words= s.charAt(i)+words;
	}
	else
	{
		result=result+words;
		words="";
	}
}
result=result+words+" ";

System.out.println(result);

	}

}
