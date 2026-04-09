package String_Functions;

import java.util.Arrays;

public class Anagram {

	public static void main(String[] args) {
	 String a="saw";
	 String b="washj";
	 if(a.length()!=b.length())
	 {
		 System.out.println("not a anagram");
	 }
	 else
	 {
		 char c1[]=a.toCharArray();
		 char c2[]=b.toCharArray();
		 Arrays.sort(c1);
		 Arrays.sort(c2);
		 if(Arrays.equals(c1, c2))
		 {
			 System.out.println("it is a anagram");
		 }
		 else {
			 	 
		 System.out.println("not a anagram");	 
		 }
	 }
	}

}
