package com.ATM.BankingSystem;

import java.util.Scanner;

public class ATM_BankingSystem {

	public static void main(String[] args) {
		System.out.println("Welcome to ATM Banking System");
		Scanner sc=new Scanner(System.in);
		
		String againSav="";
		String againCur="";
		String again="";
		double FinalSavbal=10000;
		double FinalCurbal=20000;
		do {
		System.out.println("Enter an account type");
		String acType=sc.nextLine();
		switch(acType) {
		case "savings" ->{
			do {
			System.out.println("Select your operation(check_balance / withdraw / deposit / exit):");
			String operation=sc.nextLine();
			switch(operation) {
			case "check_balance" ->{
				System.out.println("Available balance: "+FinalSavbal);
			}
			case "withdraw" ->{
				System.out.println("Enter withdraw amount: ");
				double withdraw=sc.nextDouble();
				sc.nextLine();
				if(withdraw<=FinalSavbal && withdraw>0) {
				System.out.println("Withdraw amount "+withdraw+" "+"transaction is success.");
				FinalSavbal-=withdraw;
				}else {
					System.out.println("Insufficient balance.");
				}
			}
			case "deposit" ->{
				System.out.println("Enter deposit amount: ");
				double deposit=sc.nextDouble();
				sc.nextLine();
				if(deposit>0) {
				System.out.println("Deposit amount "+deposit+" "+"transaction is success.");
				FinalSavbal+=deposit;
				}else {
					System.out.println("Invalid deposit amount");
				}
			}
			case "exit" ->{
				System.out.println("Thank you.");
				break;
			}
			default -> {
				System.out.println("Enter valid operation only.");
			}
			}
			System.out.println("Do you want to continue, y for yes! n for no");
			againSav=sc.next();
			sc.nextLine();
			}while(againSav.equalsIgnoreCase("y"));
			}
		
		
		case "current" ->{
			do {
				System.out.println("Select your operation(check_balance / withdraw / deposit / exit):");
				String operation=sc.nextLine();
				switch(operation) {
				case "check_balance" ->{
					System.out.println("Available balance: "+FinalCurbal);
				}
				case "withdraw" ->{
					System.out.println("Enter withdraw amount: ");
					double withdraw=sc.nextDouble();
					sc.nextLine();
					if(withdraw<=FinalCurbal && withdraw>0) {
					System.out.println("Withdraw amount "+withdraw+" "+"transaction is success.");
					FinalCurbal-=withdraw;
					}else {
						System.out.println("Insufficient balance.");
					}
				}
				case "deposit" ->{
					System.out.println("Enter deposit amount: ");
					double deposit=sc.nextDouble();
					sc.nextLine();
					if(deposit>0) {
					System.out.println("Deposit amount "+deposit+" "+"transaction is success.");
					FinalCurbal+=deposit;
					}else {
						System.out.println("Invalid deposit amount");
					}
				}
				case "exit" ->{
					System.out.println("Thank you.");
					break;
				}
				default -> {
					System.out.println("Enter valid operation only.");
				}
				}
				System.out.println("Do you want to continue, y for yes! n for no");
				againCur=sc.next();
				sc.nextLine();
				}while(againCur.equalsIgnoreCase("y"));
		}
		}
		System.out.println("Do you want to re-enter account type, y for yes! n for no");
		again=sc.next();
		sc.nextLine();
		}while(again.equalsIgnoreCase("y"));
		sc.next();
	}

}
