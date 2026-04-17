package Day1;

public class TC_Statisc {

	static int num1 = 2;
	static int num2;
	static {
		System.out.println("Static block is initialized");
		num2 = num1 * 4;
	}

	static void mymethod(int num3) {
		System.out.println("num1:" + num1);
		System.out.println("num2:" + num2);
		System.out.println("num3:" + num3);
	}

	public static void main(String[] args) {
		mymethod(5);

	}

}
