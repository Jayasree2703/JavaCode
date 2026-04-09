package String_Functions;

public class Child {

	public static void main(String[] args) {
		StringBuffer sb=new StringBuffer("Welcome to world");
		sb.reverse();
		System.out.println("Reverse of string is:"+sb);
		sb.reverse();
		sb.subSequence(02, 4);
		System.out.println("sub sequence of string is:"+sb.subSequence(2, 4));
		
		System.out.println("Sub string of string is:"+sb.substring(5,10));
		sb.insert(11, "the ");
		System.out.println("updated string is:"+sb);
				

	}

}
