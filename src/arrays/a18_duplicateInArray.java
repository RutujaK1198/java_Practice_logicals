package arrays;

public class a18_duplicateInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]= {34,5,90,15,12,31,7,5,7};
		
		for(int i=0; i<a.length; i++)
		{
			for(int j=i+1; j<a.length; j++)
			{
				if(a[i]==a[j])
				{
					System.out.println("Duplicate number is "+a[j]);
				}
			}
		}
	}

}
