package String_Functions;

public class ReverseString {

	public static void main(String[] args) {
		String a="Selenium";
		String b="";
		String h="RadaR";
		String d="";
		for(int i=a.length()-1;i>=0;i--)
		{
			
			char c=a.charAt(i);
			b=b+c;
			
		}
		for(int i=h.length()-1;i>=0;i--)
		{
			
			char c1=h.charAt(i);
			d=d+c1;
			
		}
		
		if(a.matches(b))
		{
			System.out.println(a+"is palindrome");
		}
		else
		{
			System.out.println(a+" is not a palindrome");
		}
		if(h.matches(d))
		{
			System.out.println(h+" is palindrome");
		}
		else
		{
			System.out.println("not a palindrome");
		}

	}

}
