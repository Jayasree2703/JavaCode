package String_Functions;

public class CountOfSpaces {
	 static int num=0,ch=0;
	public static void main(String[] args) {
		
		String sen="Hello12 Every34 One08";
		char c[]=sen.toCharArray();
		for(int i=0;i<sen.length();i++)
		{
		   boolean b=Character.isDigit(c[i]);
		   boolean b1=Character.isAlphabetic(c[i]);
		   if(b==true)
		   {
			   num++;
		   }
		   if(b1==true)
		   {
			  ch++; 
		   }

	}
		System.out.println("char,numeric value is:"+ch+","+num);

}
}
