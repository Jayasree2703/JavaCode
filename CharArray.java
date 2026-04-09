package String_Functions;

import java.util.Arrays;

public class CharArray {

	public static void main(String[] args) {
		double[] num=new double[5];
		num[0]=2.4;
		num[1]=4.7;
		num[2]=6.8;
		num[3]=9.89;
		num[4]=890.765;
		System.out.println("Double array is:"+Arrays.toString(num));
		String [] name=new String[4];
        name[0]="Khanishka";
        name[1]="Karthikeya";
        name[2]="Thrinadh";
        name[3]="Jayasree";
		System.out.println("String array is:"+Arrays.toString(name));
		name[1]="hi";
		System.out.println("String array is:"+Arrays.toString(name));

	}

}
