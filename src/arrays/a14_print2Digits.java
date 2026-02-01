package arrays;

public class a14_print2Digits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]= {1,34,67,90,55,12,45,67};
		
		for(int i=0; i<a.length;i++)
		{
			if(a[i]>10 && a[i]<99)
			{
				System.out.println(a[i]);
			}
		}
	}

}
