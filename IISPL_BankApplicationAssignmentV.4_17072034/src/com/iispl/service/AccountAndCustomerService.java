package com.iispl.service;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.UUID;

import com.iispl.enums.TransactionType;
import com.iispl.enums.ValidationStatus;
import com.iispl.exceptions.InSufficientFundException;
import com.iispl.model.Account;
import com.iispl.model.CurrentAccount;
import com.iispl.model.Customer;
import com.iispl.model.SavingAccount;
import com.iispl.model.Transaction;

public class AccountAndCustomerService {
	static Customer customer;
	List<Transaction> transactionList;
	List<Customer> customerList = new ArrayList<Customer>();

	//displaying all account details of a customer
	public static void displayAccountDetails(List<Customer> customerList, Scanner sc) {
		System.out.println("Enter customer code");
		String customerCode = sc.next();
		System.out.println("-------  Details -------");
		System.out.println();
		String selectedCustomer = null;
		for (Customer customer : customerList) {
			selectedCustomer = customer.getCustomerCode();
			if (customer.getCustomerCode().equals(customerCode)) {	
				System.out.println("Customer code: " + customer.getCustomerCode());
				System.out.println("Customer name: " + customer.getCustomerName());
				System.out.println("AccountNumber" + "      " + "Balance" + "            " + "Status");

				for (Account account : customer.getAccountList()) {
					System.out.println(account.getAccountNumber() + "               " + account.getBalance()
							+ "           " + AccountAndCustomerService.isAccountActive(account));
				}

				break;
			}
		}
		if (selectedCustomer == null) {
			System.out.println("Customer  not found");
		}

	}

	// creating account
	public static Account createAccount(Scanner sc) {
		System.out.println("Enter Account Number");
		String accountNumber = sc.next();
		System.out.println("Enter Account Balance");
		BigDecimal accountBalance = sc.nextBigDecimal();
		System.out.println("1.Current account , 2.Savings account");
		int choice = sc.nextInt();
		if (choice == 1) {
			System.out.println("Enter GST Number");
			BigDecimal gstNumber = sc.nextBigDecimal();
			Account currentAccount = new CurrentAccount(accountNumber, accountBalance, true,
					new ArrayList<Transaction>(), gstNumber);
			System.out.println("Current account created successfully");
			return currentAccount;
		}
		System.out.println("Enter rate of interest");
		BigDecimal rateOfInterest = sc.nextBigDecimal();
		Account savingsAccount = new SavingAccount(accountNumber, accountBalance, true, new ArrayList<Transaction>(),
				rateOfInterest);
		System.out.println("Savings  account created successfully");
		return savingsAccount;
	}

	// depositing money
	public static BigDecimal depositAmount(Account account1, BigDecimal amount) {
		BigDecimal newAmount = new BigDecimal("0");
		if (AccountAndCustomerService.isValidAmount(account1, amount) == ValidationStatus.VALID_AMOUNT) {
			newAmount = account1.getBalance().add(amount);
			account1.setBalance(newAmount);
		}
		Transaction transaction = new Transaction(UUID.randomUUID().toString(), TransactionType.DEPOSIT, amount,
				LocalDate.now());
		account1.getTransactionList().add(transaction);
		System.out.println("Amount deposited successfully");
		return newAmount;

	}

	//returning account status
	public static String isAccountActive(Account account) {
		if (account.isActive())
			return "ACTIVE";
		return "INACTIVE";
	}

	// withdrawal money
	public static BigDecimal withdrawMoney(Account account, BigDecimal amount){
		BigDecimal newAmount = new BigDecimal("0");
		if (AccountAndCustomerService.isValidAmount(account, amount) == ValidationStatus.VALID_AMOUNT && AccountAndCustomerService.isSufficientFund(account, amount)) {
			newAmount = account.getBalance().subtract(amount);
			account.setBalance(newAmount);
			Transaction transaction = new Transaction(UUID.randomUUID().toString(), TransactionType.WITHDRAW, amount,
					LocalDate.now());
			account.getTransactionList().add(transaction);
			System.out.println("Amount withdrawal successfully");
			return newAmount;

		}
		
		else {
			throw new InSufficientFundException();
		}
	}

	// deactivating the account
	public static String deacivateAccount(Account account) {
		if (account.isActive()) {
			account.setActive(false);
		}
		return "Account deactivate successfully";

	}
	public static boolean isSufficientFund(Account account,BigDecimal amount) {
		return account.getBalance().compareTo(amount)>=0;
		
	}

	// validating account number
	public static ValidationStatus isValidAccountNumber(String AccountNumber, Account account) {
		if (account.getAccountNumber().equals(AccountNumber)) {
			System.out.println("Duplicate Account");
		} else if (account.getAccountNumber().isEmpty() || account.getAccountNumber().equals(null)
				|| account.getAccountNumber().length() != 6) {
			System.out.println("Invalid account number");
		}
		return ValidationStatus.VALID_ACCOUNT_NUMBER;
	}

	// validating customer code
	public static ValidationStatus isValidCustomerCode(String customerCode, Customer customer) {

		if (customer.getCustomerCode().isEmpty() || customer.getCustomerCode().equals(null)
				|| customer.getCustomerCode().length() != 6) {
			System.out.println("Invalid customer code");
		}
		return ValidationStatus.VALID_CUSTOMER_CODE;
	}

	// validating amount
	public static ValidationStatus isValidAmount(Account account, BigDecimal balance) {
		if (account.getBalance().compareTo(BigDecimal.ZERO) <= 0) {
			System.out.println("invalid balance");
		}
		return ValidationStatus.VALID_AMOUNT;
	}

	// creating customer
	public static Customer createCustomer(Scanner sc, List<Customer> customerList) {
		List<Account> accountList = new ArrayList<Account>();
		System.out.println("Enter customer code");
		String customerCode = sc.next();
		Account account;
		for (Customer customer : customerList) {
			if (customerCode.equals(customer.getCustomerCode())) {
				System.out.println("Existing customer found");
				account = AccountAndCustomerService.createAccount(sc);
				customer.getAccountList().add(account);
				return customer;
			}
		}
		System.out.println("Enter customer name");
		String customerName = sc.next();
		account = AccountAndCustomerService.createAccount(sc);
		accountList.add(account);
		customer = new Customer(customerCode, customerName, accountList);
		return customer;
	}
 
	//Display all transactions of an account
	public static void displayAllTransactions(List<Customer> customerList, String accountNumber) {
		for (Customer customer : customerList) {
			for (Account account : customer.getAccountList()) {
				if (accountNumber.equals(account.getAccountNumber())) {
					System.out.println("TransactionId " + "           " + "Transaction amount" + "                 "
							+ "Transaction type"+"             "+ "Total Balance");
					for (Transaction transaction : account.getTransactionList()) {
						System.out.println(transaction.getTransactionId() + "     " + transaction.getAmount() + "  "
								+ transaction.getTransactionType()+"             "+account.getBalance());
					}
					return;
				}

			}

		}
		System.out.println("Account not found");

	}
	//Displaying transaction by TransactionId
	public static void displayTransactionById(List<Customer> customerList,String transactionId) {
		for(Customer customer:customerList) {
			for(Account account:customer.getAccountList()) {
				for(Transaction transaction : account.getTransactionList()) {
					System.out.println("TransactionId"+"             "+"Transaction amount"+ "                 "
							+ "Transaction type" + "             "+ "Total Balance");
					if(transaction.getTransactionId().equals(transactionId)) {
						System.out.println(transaction.getTransactionId() + "     " + transaction.getAmount() + "  "
								+ transaction.getTransactionType()+"             "+account.getBalance());
						
					}
					return;
				}
			}
		}
		System.out.println("Transactions are not done");
	}
	
	//Creating Transaction
	public static void createTransaction(Account account,BigDecimal amount,Scanner sc)  {
		System.out.println("1.Deposit"+ "  "+"2.Withdraw");
		int choice = sc.nextInt();
		if(choice == 1)
		   depositAmount(account, amount);
	    try {
	    	if(choice == 2) {
		    	withdrawMoney(account, amount);
		    }
	    }
	    catch(InSufficientFundException ex) {
	    	System.out.println(ex.getMessage());
	    }
			
		
	}
	

}
