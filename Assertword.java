package module2;

public class Assertword {

	public static void main(String[] args) {
		
		String a="Hi";
		System.out.println("STart the Main Method");
        assert a.length()==5:"failed";
        System.out.println("End the main method");

	}

}
