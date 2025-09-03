package com.codegnan.javaconditionalstatements;
import java.util.Scanner;

public class Withdraw {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		double account_balance = 50000.0;
		System.out.println("Enter withdraw amount :");
		double withdraw_amount = sc.nextDouble();
		if(withdraw_amount<=account_balance) {
			account_balance -= withdraw_amount;
			System.out.println("Withdraw Amount  :" + withdraw_amount + "Successfully available balance is :" + account_balance);
			
			
		}else {
			System.out.println("Insufficient balance");
		}
		sc.close();
		

	}

}
