package Day1;

public class TC_Constructor {

	int id;
	String name;

	TC_Constructor(int a, String b) {
		this.id = a;
		this.name = b;
	}

	TC_Constructor(int c) {
		this.id = c;
		this.name = "satish";

	}

	TC_Constructor() {
		id = 1;
		name = "Abhi";
	}

	public static void main(String[] args) {
		TC_Constructor obj1 = new TC_Constructor(100, "Adi");
		System.out.println("id: " + obj1.id);
		System.out.println("name: " + obj1.name);

	}

}
