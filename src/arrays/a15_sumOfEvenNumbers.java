package arrays;

public class a15_sumOfEvenNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]= {1,34,67,90,55,12,45,67};
		int sum=0;
		
		for(int i=0; i<a.length; i++)
		{
			if(a[i]%2==0)
			{
				sum=sum+a[i];
			}
		}
		
		System.out.println("SUm of even numbers is "+sum);
	}

}
