package String_Functions;

public class Class2 {

	public static void main(String[] args) {
		String a="Selenium";
		String b="Java";
		String c="selenium";
		String d="nium";
		System.out.println("sub string of the string is:"+a.substring(2, 6));
		System.out.println("Contains of the string is:"+a.contains(d));
		System.out.println("Matches of the string is:"+a.matches(c));
		System.out.println("Replaces of the character is:"+a.replace('l', 'k'));
		System.out.println("Replaces of the string is:"+a.replaceAll("[a-z]", ""));
		System.out.println(b.indexOf('v'));
        System.out.println(d.charAt(2));
        

	}

}
