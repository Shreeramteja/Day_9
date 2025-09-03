package com.codegnan.javaconditionalstatements;

import java.util.Scanner;

public class Count_Digits {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number :");
		int a = sc.nextInt();
		int count  = 0;
		int sum = 0;
		while(a>0) {
			int b=a%10;
			a=a/10;
			sum = sum + b;
			
			
		}
		System.out.println(sum);
		sc.close();

	}

}
