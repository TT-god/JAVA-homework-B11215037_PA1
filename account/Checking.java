package account;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/*
Checking: interest is computed daily; there's no fee for 
withdrawals; there is a minimum balance of $1000.
*/
 public class Checking implement Account{
	LocalDate lastInterestDate;
	int interest;
	Checking(int balanceSet,String AccountName,int Interest){
		lastInterestDate = LocalDate.now() ;
		bankBalance = balanceSet;
		name =AccountName;
		interest=Interest;
	}
	public static void main(String[] args){
		int getBalance(){
			return bankBalance;
		};
		void withdraw(int withdraw){
			bankBalance -=withdrawMoney;
		};
		void deposit(int depositMoney){
			bankBalance += depositMoney;
		};
		void computeInterest(){
			nowDate =LocalDate.now();
			long days =ChronoUnit.DAYS.between(lastInterestDate,nowDate);
			lastInterestDate=nowDate;
			bankBalance += (bankBalance*interest/365/100);
		};
	}
	
 }