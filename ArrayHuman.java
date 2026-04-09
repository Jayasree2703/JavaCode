package String_Functions;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayHuman {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the size of the Array");
		int size=s.nextInt();
		int rollno1[]=new int[size];
		int rollno2[]=new int[size];
		for(int i=0;i<size;i++)
		{
			
			System.out.println("Please enter the value at index-> "+i);
	        System.out.println("Please enter for 1st Array:");
	        rollno1[i]=s.nextInt();
	        System.out.println("Please enter for 2nd Array:");
	        rollno2[i]=s.nextInt();
				}
		System.out.println(Arrays.toString(rollno1));
        System.out.println(Arrays.toString(rollno2));

        if(Arrays.equals(rollno1, rollno2))
        {
                System.out.println("The 2 Arrays are Equal");
        }
        else
        {
                System.out.println("The 2 Arrays are NOT Equal");
        }
        s.close();

	}}
