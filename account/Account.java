package account;
import java.time.LocalDate;

public class Account{
	String name;
	int bankBalance;
	LocalDate lastInterestDate;
	int interest;
	
	public Account(int balanceSet,String AccountName,int Interest){
		lastInterestDate = LocalDate.now() ;
		bankBalance = balanceSet;
		name =AccountName;
		interest=Interest;
	};
	
	public int getBalance(){
		return bankBalance;
	};
	public void printBalance(){
		System.out.println("Account balance: " + bankBalance);		
	};
	
	public String getName(){
		return name;
	} 	
	public void printName(){		
		System.out.println("account name: " + name);
	}
	
	public void withdraw(int withdrawMoney){
		bankBalance = bankBalance - withdrawMoney;
		System.out.println("Withdraw money: " + withdrawMoney);
		printBalance();
	};
	
	public void deposit(int depositMoney){
		bankBalance += depositMoney;
		System.out.println("Deposit money: " + depositMoney);
		printBalance();
	};
	
	void computeInterest(){};
	
	public void dayChange(int AfterDays){
		if(AfterDays>0){
			lastInterestDate =lastInterestDate.minusDays(AfterDays);//test only
		}
		else{
			
		}
	}
	public void monthChange(int AfterMonth){
		if(AfterMonth>0){
			lastInterestDate =lastInterestDate.minusMonths(AfterMonth);//test only
		}
		else{
			
		}
	}
}