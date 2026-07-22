package com.iispl.main;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.iispl.enums.TransactionType;
import com.iispl.exceptions.InSufficientFundException;
import com.iispl.model.Account;
import com.iispl.model.Customer;
import com.iispl.service.AccountAndCustomerService;

public class BankApplication {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		char mainMenu;
		BigDecimal amount;
		String accountNum;
		Customer customer;
		List<Customer> customerList = new ArrayList<Customer>();

		do {
			// Main Menu
			System.out.println("1.Admin  , 2.Customer");
			int chose = sc.nextInt();
			switch(chose) {
			case 1 :
				System.out.println("1.Create Account"+"   "+"2.View All Accounts"+"   "+"3.Deactivate Account"+"    "
			    +"4.Create Transaction"+"  "+"5.View All Transactions");
				int chosen = sc.nextInt();
				switch(chosen) {
				case 1:
					customer = AccountAndCustomerService.createCustomer(sc,customerList);
					if(!customerList.contains(customer))
					     customerList.add(customer);

					break;
				case 2:
					AccountAndCustomerService.displayAccountDetails(customerList,sc);
					break;
				case 3:
					for (Customer customer1 : customerList) {
						for (Account account: customer1.getAccountList()) {
							System.out.println(AccountAndCustomerService.deacivateAccount(account));
						}

					}

					break;
				case 4:
					accountNum = BankApplication.getNumberFromCustomer();
					amount = BankApplication.getAmountFromCustomer();
					boolean found = false;
					for(Customer customer1 : customerList) {
						for(Account account : customer1.getAccountList()) {
							if(accountNum.equals(account.getAccountNumber())) {
								AccountAndCustomerService.createTransaction(account, amount,sc);
								found = true;
								break;
								
							}
						
						}
						if(found) {
							break;
						}
						
					} 
					if(!found)
					   System.out.println("Account not found");
					
					break;
				case 5:
					accountNum = BankApplication.getNumberFromCustomer();
					AccountAndCustomerService.displayAllTransactions(customerList, accountNum);
					break;
				default :
					System.out.println("Invalid case");
					break;	
				}
			break;
			case 2:
				System.out.println("1.deposit money"+"  "+"2.withdraw money" +"3.view all transactions"+"  "+"4.view transaction by Id");
				int choice2 = sc.nextInt();
				switch(choice2) {
				case 1:
					accountNum = BankApplication.getNumberFromCustomer();
					for (Customer customer1 : customerList) {
						for (Account account1 : customer1.getAccountList()) {
							String accountNumber = account1.getAccountNumber();
							if (accountNumber.equals(accountNum) && account1.isActive()) {
								amount = BankApplication.getAmountFromCustomer();
								System.out.println(AccountAndCustomerService.depositAmount(account1, amount));
							}

						}

					}

					break;
				case 2 :
					try {
						accountNum = BankApplication.getNumberFromCustomer();
						for (Customer customer1 : customerList) {
							for (Account account1 : customer1.getAccountList()) {
								String accountNumber = account1.getAccountNumber();
								if (accountNumber.equals(accountNum) && account1.isActive()) {
									amount = BankApplication.getAmountFromCustomer();
									System.out.println(AccountAndCustomerService.withdrawMoney(account1, amount));
									
								}

							}

						}
					}
					catch(InSufficientFundException ex) {
						System.out.println(ex.getMessage());
					}
					break;
				case 3 :
					accountNum = BankApplication.getNumberFromCustomer();
					AccountAndCustomerService.displayAllTransactions(customerList, accountNum);
					break;
				case 4:
					System.out.println("Enter Transaction Id");
					String transactionId = sc.next();
					AccountAndCustomerService.displayTransactionById(customerList, transactionId);
					break;
				default :
					System.out.println("Invalid case");
					
					
				}
			}

			System.out.println("Go to main menu (y/n)");
			mainMenu = sc.next().charAt(0);

		} while (mainMenu == 'y');

	}

	public static BigDecimal getAmountFromCustomer() {

		System.out.println("Enter amount");
		return sc.nextBigDecimal();
	}

	public static String getNumberFromCustomer() {
		System.out.println("choose an account");
		return sc.next();

	}
}
