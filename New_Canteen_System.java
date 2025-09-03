package com.codegnan.javaconditionalstatements;

import java.util.Scanner;

public class New_Canteen_System {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int teap = 10;
		int cofeep = 15;
		int samosap = 20;
		int teaq = 0, cofeeq = 0, samosaq = 0;
		int choice;
		double taxrate = 0.05;
		do {
			System.out.println("Canteen Menu");
			System.out.println("1. View Menu");
			System.out.println("2. Order Items");
			System.out.println("3. View Bill");
            System.out.println("4.Checkout and exit");
            System.out.println("Enter your choice :");
             choice = sc.nextInt();
            switch(choice) {
            case 1:
            	System.out.println("Menu");
            	System.out.println("1.Tea"+" -" + teap);
            	System.out.println("2.Cofee"+" -" + cofeep);
            	System.out.println("3. Samosa"+" -" + samosap);
            case 2:
            	System.out.println("Enter the number to order(1-3) :");
            	int item = sc.nextInt();
            	System.out.println("Enter quantity");
            	int qty = sc.nextInt();
            	if(qty<=0) {
            		System.out.println("Quantity must be greater than 0");
            		break;
            	}
            	switch(item) {
            	case 1:
            		teaq += qty;
            		System.out.println(qty+" Tea Added");
            		break;
            	case 2:
            		cofeeq += qty;
            		System.out.println(qty+" cofee Added");
            		break;
            	case 3:
            		samosaq += qty;
            		System.out.println(qty+" Samosa Added");
            		break;
            	default:
            			System.out.println("Invalid Item Number.......Please choose between 1-3");
            			break;
            	}
            	break;
            	
            case 3:
            	int teat = teaq*teap;
            	int cofeet = cofeeq*cofeep;
            	int samosat = samosaq*samosap;
            	int sub_total = teat+cofeet+samosat;
            	double tax = taxrate *sub_total;
            	double grand_total = sub_total+ tax;
            	System.out.println("Bill");
            	if(teaq>0) {
            		System.out.println("Tea X :"+teaq+" =$" + teat);
            	}
            	if(cofeeq>0) {
            		System.out.println("Cofee X :"+cofeeq+" =$" + cofeet);
            	}
            	if(samosaq>0) {
            		System.out.println("Tea X :"+teaq+" =$" + samosat);
            	}
            	if(sub_total == 0) {
            		System.out.println("No Itmes orderes yet");
            	}else {
            		System.out.println("Sub Total :" + sub_total);
            		System.out.println("Tax(5%)"+tax);
            		System.out.println("total = " + grand_total);
            	}
            	break;
            case 4:
            	System.out.println("Thank Yoy");
            	break;
             default:
            	 System.out.println("Invalid Choice");
            	 break;
            	 
            }

			
			
			
		}while(choice !=4);
		sc.close();
		
		

	}

}
