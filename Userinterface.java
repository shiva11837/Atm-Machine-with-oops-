package atm;

import java.util.Scanner;

public class UseInterface {
	public static void main(String[] args) {
		Atmimplements imp = new Atmimplements();
		Scanner sc = new Scanner(System.in);
		int num = 123456;
		int pin = 123;
		System.out.println("--Welcome to atm machine--");
		System.out.println("enter number");
		int num1 = sc.nextInt();
		System.out.println("enter pin");
		int pin1 = sc.nextInt();
		if (num1 == num && pin1 == pin) {
			int ch = 0;
			while (ch != 5) {
				System.out.println("\nchoose your choice\n 1.view balance\n 2.withdraw\n 3.deposit\n 4.view statement\n 5.exit");
				ch = sc.nextInt();

				if (ch == 1) {
					imp.viewBalance();
				} else if (ch == 2) {
					System.out.println("enter withdraw amount");
					double withdrawamt = sc.nextDouble();
					imp.withdraw(withdrawamt);
				} else if (ch == 3) {
					System.out.println("enter amount to deposit");
					double depositamt = sc.nextDouble();
					imp.deposit(depositamt);
				} else if (ch == 4) {
					imp.viewministatement();
				} else if (ch == 5) {
					System.out.println("take your card, thank you");
				} else {
					System.out.println("invalid choice, try again");
				}
			}
		} else {
			System.out.println("please enter correct number and pin");
		}
		sc.close();
	}
}
