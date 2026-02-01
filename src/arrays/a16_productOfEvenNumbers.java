package arrays;

public class a16_productOfEvenNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]= {1,34,5,90,15,12,31,7};
		int prod=1;
		
		for(int i=0; i<a.length;i++)
		{
			if(a[i]%2!=0)
			{
				prod=prod*a[i];
				
			}
		}
             System.out.println(prod);
	}

}
