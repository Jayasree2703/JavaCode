package String_Functions;

import java.util.Arrays;

public class NumberInArray {

	public static void main(String[] args) {
		int num[]=new int[5];
		int copy[]=new int[num.length];
		
		
		num[0]=12;
		num[1]=24;
		num[2]=36;
		num[3]=48;
		num[4]=54;
		for(int i=0,j=num.length-1;i<num.length;i++,j--)
		{
					
			copy[j]=num[i];
		
		}
		
		System.out.println("reverse copy of the array is:"+Arrays.toString(copy));

	}

}
