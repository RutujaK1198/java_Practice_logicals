package arrays;

public class a22_moveZerosToRight {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		int a[]={0,1,2,4,0,5,0,7};
		int count=0;
		
		for(int i=0; i<a.length; i++) {
			
			if(a[i]!=0)
			{
				
				a[count++]=a[i];
			}
		}
		
		while(count<a.length)
		{
			a[count++]=0;
		}
		
		 for (int i = 0; i < a.length; i++) {
		        System.out.print(a[i] + " ");
		    }
	}

}
