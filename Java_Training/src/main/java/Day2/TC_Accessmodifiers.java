package Day2;

public class TC_Accessmodifiers {

	static class A {
		private int x = 100;// private modifier

		public int getX() {
			return x;
		}
	}

	static class B {
		int x2 = 100; // default modifier
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		A objA = new A();
		B objB = new B();
		System.out.println(objA.getX());// wont allow private

		System.out.println(objB.x2);

	}

}
