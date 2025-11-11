package account;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
/*
- Saving: monthly interest; fee of $1 for every transaction, except
  the first three per month are free; no minimum balance.
*/
public class Saving extends Account{
	public Saving(int balanceSet,String AccountName,int Interest){
		super(balanceSet,AccountName,Interest);
		System.out.println("Saving account " + name + " create");
	}
}
