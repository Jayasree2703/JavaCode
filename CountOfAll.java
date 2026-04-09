package String_Functions;

import java.util.Arrays;

public class CountOfAll {

	   	    static int countOfAlpha=0;
	        static int countOfNumeric=0;
	        static int countOfSpace=0;
	        static int countOfSpecialChar=0;

	        public static void main(String[] args) 
	        {
	        String input="J N no 5 Hyderabad **%$#@";
	        
	        char []c1=input.toCharArray();
	        System.out.println(Arrays.toString(c1));
	        for(int i=0;i<c1.length;i++)
	        {

	        boolean b1= Character.isDigit(c1[i]);
	        if(b1==true)
	        {
	                countOfNumeric++;
	        }
	        boolean b2= Character.isAlphabetic(c1[i]);
	        if(b2==true)
	        {
	                countOfAlpha++;
	        }
	        
	        boolean b3=Character.isWhitespace(c1[i]);
	        if(b3==true)
	        {
	                countOfSpace++;
	        }
	        }        
	        System.out.println("Count of Aphabets -> "+countOfAlpha);
	        System.out.println("Count of digit is-> "+countOfNumeric);
	        System.out.println("Count of space is-> "+countOfSpace);

	        countOfSpecialChar=input.length()-(countOfAlpha+countOfNumeric+countOfSpace);
	        
	        System.out.println("Count of specialchar is-> "+countOfSpecialChar);

	}

}
