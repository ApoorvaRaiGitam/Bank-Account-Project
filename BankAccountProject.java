import java.util.Scanner;
import java.util.ArrayList;
import java.text.DecimalFormat;

class Account{
	private String name;
	private int accNo;
	private double balance;
	private Scanner input;
	Account(String newName, int newAccNo, double newBalance, Scanner newScanner){
		name=newName;
		accNo=newAccNo;
		balance=newBalance;
		input=newScanner;
	}
	void checkBalance(int pass){
		if(pass!=accNo){
			System.out.println("Access denied, incorrect account number");
		}else{
			DecimalFormat df = new DecimalFormat("#.##");
			String fv=df.format(balance);
			double r=Double.parseDouble(fv);
			System.out.println("Current balance: $"+r);
		}
	}
	void deposit(int pass){
		double depositAmount;
		if(pass!=accNo){
			System.out.println("Access denied, incorrect account number");
		}else{
			System.out.println("Enter an amount to deposit: ");
			depositAmount=input.nextDouble();
			if(depositAmount<0){
				System.out.println("Logic error. You may not deposit an amount less than zero.");
			}else{
				this.balance+=depositAmount;
				System.out.println("Money deposited successfully.");
			}
		}
	}
	void withdraw(int pass){
		int negFlag=0, excessFlag=0;
		double withdrawAmount;
		if(pass!=accNo){
			System.out.println("Access denied, incorrect account number");
		}else{
			System.out.println("Enter an amount to withdraw: ");
			withdrawAmount=input.nextDouble();
			if(withdrawAmount>this.balance){
				System.out.println("Request denied. You may not withdraw an amount greater than your current balance.");
				excessFlag=1;
			}
			if(withdrawAmount<0){
				System.out.println("Logic error. You may not withdraw an amount less than zero.");
				negFlag=1;
			}
			if((negFlag==0)&&(excessFlag==0)){
				this.balance-=withdrawAmount;
				System.out.println("Money withdrawn successfully");
			}
		}
	}
}

class BankAccountProject{
	public static void main(String[] args){
		ArrayList<String>names=new ArrayList<String>();
		ArrayList<Account>accounts=new ArrayList<Account>();
		int accMax=10, workCounter=1, accountCounter=0, task, accNoHolder, presenceCheck=0;
		Scanner input=new Scanner(System.in);
		String nameHolder;
		double balanceHolder;
		while(workCounter==1){
			System.out.println("Number of accounts: "+accountCounter+"/"+accMax);
			System.out.println("1: Create account, 2: Check balance, 3: Withdraw money, 4: Deposit money, 5: Exit");
			System.out.println("Please choose an action: ");
			task=input.nextInt();
			switch(task){
				case 1:
					if(accountCounter==accMax){
						System.out.println("Error: account creation limit reached.");
					}else{
						nameHolder=input.nextLine();
						System.out.println("Enter name: ");
						nameHolder=input.nextLine();
						names.add(nameHolder);
						System.out.println("Enter account number: ");
						accNoHolder=input.nextInt();
						System.out.println("Enter starting balance: ");
						balanceHolder=input.nextDouble();
						accountCounter+=1;
						Account newAcc=new Account(nameHolder, accNoHolder, balanceHolder, input);
						accounts.add(newAcc);
					}
					break;
				case 2:
					presenceCheck=0;
					if(accountCounter==0){
						System.out.println("No accounts have been created yet.");
					}else{
						nameHolder=input.nextLine();
						System.out.println("Enter account holder name: ");
						nameHolder=input.nextLine();
						for(int i=0; i<names.size(); i++){
							if(names.get(i).equals(nameHolder)){
								presenceCheck=1;
								Account Item=accounts.get(i);
								System.out.println("Enter account pin number: ");
								accNoHolder=input.nextInt();
								Item.checkBalance(accNoHolder);
								break;
							}
						}
						if(presenceCheck==0){
							System.out.println("No account of that name exists.");
						}
					}
					break;
				case 3:
					presenceCheck=0;
					if(accountCounter==0){
						System.out.println("No accounts have been created yet.");
					}else{
						nameHolder=input.nextLine();
						System.out.println("Enter account holder name: ");
						nameHolder=input.nextLine();
						for(int i=0; i<names.size(); i++){
							if(names.get(i).equals(nameHolder)){
								presenceCheck=1;
								Account Item=accounts.get(i);
								System.out.println("Enter account pin number: ");
								accNoHolder=input.nextInt();
								Item.withdraw(accNoHolder);
							}
						}
						if(presenceCheck==0){
							System.out.println("No account of that name exists.");
						}
					}
					break;
				case 4:
					presenceCheck=0;
					if(accountCounter==0){
						System.out.println("No accounts have been created yet.");
					}else{
						nameHolder=input.nextLine();
						System.out.println("Enter account holder name: ");
						nameHolder=input.nextLine();
						for(int i=0; i<names.size(); i++){
							if(names.get(i).equals(nameHolder)){
								presenceCheck=1;
								Account Item=accounts.get(i);
								System.out.println("Enter account pin number: ");
								accNoHolder=input.nextInt();
								Item.deposit(accNoHolder);
							}
						}
						if(presenceCheck==0){
							System.out.println("No account of that name exists.");
						}
					}
					break;
				case 5:
					System.out.println("Exiting application...");
					workCounter=0;
					break;
				default:
					System.out.println("Invalid access code. Please enter a valid access code.");
			}
			System.out.println(" ");
		}
		input.close();
	}
}
