package Day2;

enum Day {
	Monday, Tuesday, Wednesday, Thursday, Friday, Saturday, Sunday
}

public class TC_Enum {

	public static void main(String[] args) {

		Day d = Day.Tuesday;

		switch (d) {
		case Monday:
			System.out.println("This is the first day");
			break;
		case Tuesday:
			System.out.println("This is the Second day");
			break;
		}

	}

}
