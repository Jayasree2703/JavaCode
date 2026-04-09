package String_Functions;

public class Class1 {

	public static void main(String[] args) {
		String a="Selenium";
		String b="Java";
		String c="selenium";
		String d="    Happy Birthday";
		System.out.println("Length of the string is:"+a.length());
		System.out.println("upper case of the string is:"+a.toUpperCase());
		System.out.println("Lower case of the string is:"+a.toLowerCase());
		System.out.println("Trim of the string is:"+d.trim());
		System.out.println("Concatination of the string is:"+a.concat(b));
		System.out.println("equals of the strings is:"+a.equals(b));
		System.out.println("Equals Ignore case of the string is:"+a.equalsIgnoreCase(c));
		
	}

}
