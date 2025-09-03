package com.codegnan.javaconditionalstatements;

import java.util.Scanner;

public class Reverse_Number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number");
		int a = sc.nextInt();
		int val = 0;
		while(a!=0) {
			int digit = a%10;
			 val = val*10+digit;
			a = a/10;
			
			
		}
		if(val<0) {
			val = val*(-1);
		}
		System.out.println(val); 

	}

}
