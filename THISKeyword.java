package module2;

public class THISKeyword {
	private int a=10;
	void print(int b)
	{
		this.a=b;
		System.out.println(a);
		
	}
	public static void main(String[] args) {
		THISKeyword t=new THISKeyword();
		t.print(15);
    
	}

}
