package Day1;

import java.util.Scanner;

public class TC_Scanner {

	public static void main(String[] args)

	{
		Scanner sc = new Scanner(System.in);

		System.out.println("Enter your name: ");
		String name = sc.nextLine();
		System.out.println("Enter your Age: ");
		String age = sc .nextLine();
		sc.close();

	}
}
