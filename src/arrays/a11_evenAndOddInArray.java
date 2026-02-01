package arrays;

public class a11_evenAndOddInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]= {1,34,67,90,55,12,45,67};
		int count=0;
		int countOdd=0;
		System.out.println("Even numbers in array are ");
		for(int i=0; i<a.length; i++)
		{
			if(a[i]%2==0)
			{
				System.out.println(a[i]);
				count++;
			}
			
		}
		System.out.println("Count of even number is "+count);
		System.out.println();
		
		System.out.print("Odd numbers in array ");
		for(int i=0; i<a.length; i++)
		{
			if(a[i]%2!=0)
			{
				System.out.println(a[i]);
				countOdd++;
			}
			
		}
		System.out.println("Count of odd number is "+countOdd);
		
	}

}
