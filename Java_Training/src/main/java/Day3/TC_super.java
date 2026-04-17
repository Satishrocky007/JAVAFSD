package Day3;


public class TC_Inheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Child obj = new Child();
		obj.childmethod();
		obj.basemethod();

		System.out.println(obj instanceof Base);
		System.out.println(obj.name);// prints cat by default but for parent super keyword is used

	}

}
