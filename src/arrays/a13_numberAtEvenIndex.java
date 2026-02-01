package arrays;

public class a13_numberAtEvenIndex {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]= {1,34,67,90,55,12,45,67};
		
		
		System.out.println("Numbers at even index are below ");
		for(int i=0; i<a.length; i++)
		{
			if(i%2==0)
			{
				System.out.println(a[i]);
			}
		}
	}

}
