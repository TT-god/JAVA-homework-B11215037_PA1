package account;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
/*
- Loan: like a saving account, but the balance is "negative" (you owe
  the bank money, so a deposit will reduce the amount of the loan);
  you can't withdraw (i.e., loan more money) but of course you can 
  deposit (i.e., pay off part of the loan).
  */
public class Loan extends Account{
	public Loan(int balanceSet,String AccountName,int Interest){
		super(balanceSet,AccountName,Interest);
		System.out.println("Loan account " + name + " create");
	}
}
