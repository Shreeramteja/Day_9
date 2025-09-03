package com.codegnan.javaconditionalstatements;

import java.util.Scanner;

public class ATM_EXAMPLE {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		double balance = 65000;
		int pin = 4211;
		System.out.println("Enter your pin :");
		int enterpin = sc.nextInt();
		if (enterpin != pin) {
			System.out.println("Invalid pin....!");
			return;

		}
		int choice;
		do {
		System.out.println("================================");
		System.out.println("================ATM MENU ================");
		System.out.println("===============1.Check Balance=================");
		System.out.println("==================2. Deposit==============");
		System.out.println("===================3. Withdraw=============");
		System.out.println("==================4.Exit==============");
		choice = sc.nextInt();
		
		switch (choice) {
		case 1:
			System.out.println("Your balance is  :" + balance);
			break;
		case 2:
			System.out.println("Enter Deposit Money :");
			double deposit_money = sc.nextDouble();
			if (deposit_money % 100 != 0) {
				System.out.println("Please Deposit multiples of 100 like 700,1000,1200");

			} else {
				if (deposit_money < 500) {
					System.out.println("Please deposit more than 500 rupees");
				} else {
					balance += deposit_money;
					System.out
							.println("Deposited :" + deposit_money + "Successfully....updated balance is :" + balance);

				}
			}

		case 3:  
			System.out.println("Enter Withdraw Money :");
			double withdraw_money = sc.nextDouble();
			if (withdraw_money % 100 != 0) {
				System.out.println("Please Deposit multiples of 100 like 700,1000,1200");

			} else {
				if (withdraw_money < 500) {
					System.out.println("Please deposit more than 500 rupees");
				} else {
					if (withdraw_money > balance) {
						System.out.println("insufficient funds");
					} else {
						balance -= withdraw_money;
						System.out.println(
								"withdrawed :" + withdraw_money + "Successfully....updated balance is :" + balance);
					}
				}
			}
		case 4:
			System.out.println("Thank you for using ATM");
			break;
		default:
			System.out.println("invalid choice .....please enter a valid option[1-4]");
			break;

		}
		}while(choice != 4);
		sc.close();

	}

}
