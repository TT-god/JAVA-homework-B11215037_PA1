package account;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
/*
Checking: interest is computed daily; there's no fee for 
withdrawals; there is a minimum balance of $1000.
*/
 public class Checking extends Account{
	public Checking(int balanceSet,String AccountName,int Interest){
		super(balanceSet,AccountName,Interest);
		System.out.println("Checking account " + name + " create");
	}
	public void withdraw(int withdrawMoney){
		if(withdrawMoney>1000){
			super.withdraw(withdrawMoney);
		}
		else{
			System.out.println("ERROR");
		}
	}
	public void computeInterest(){
		LocalDate nowDate =LocalDate.now();
		long days =ChronoUnit.DAYS.between(lastInterestDate,nowDate);
		lastInterestDate=nowDate;
		System.out.println("The day after last day compute interest: " + days);
		System.out.println("The interest rate is: " + interest + "% and interest is " + (bankBalance*interest/365/100*days));
		bankBalance += (bankBalance*interest/365/100*days);
		printBalance();
	};
	
	
 }