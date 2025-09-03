package com.codegnan.javaconditionalstatements;
import java.util.Scanner;

public class City_Wishes {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your city name :");
		String city =sc.next();
		if(city.equalsIgnoreCase("hyderabad")) {
			System.out.println("Hello Hyderabad......Adab");
		}else {
			if(city.equalsIgnoreCase("Chennai")) {
				System.out.println("Hello madrasi.... vanakkam");
			}else {
				if(city.equalsIgnoreCase("Gujarath")) {
					System.out.println("Hello Gujarath....kem cho");
				}else {
					System.out.println("Enter valid city name");
				}
			}
		}
		sc.close();

	}

}
