package String;

public class a9_letterOccurance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
 String s="Rutuja Kulkarni";
 
 int a=s.length();
 int total_count_ltr=s.replace("u", "").length();
 
 System.out.println(a-total_count_ltr);
 
	}

}
