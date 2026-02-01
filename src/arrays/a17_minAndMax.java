package arrays;

public class a17_minAndMax {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]= {34,5,90,15,12,31,7};
		int max=a[0];
		int min=a[0];
		
		for(int i=0; i<a.length;i++)
		{
			if(a[i]>max)
			{
				max=a[i];
			}
			
			if(a[i]<min)
			{
				min=a[i];
			}
		}
		System.out.println(max+ " is the maximum number in array");
		System.out.println(min+ " is the minimum number in array");
	}

}
