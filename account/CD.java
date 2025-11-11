package account;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
/*
- CD: monthly interest; fixed amount and duration (e.g., you can open
  1 12-month CD for $5000; for the next 12 months you can't deposit
  anything and withdrawals cost a  $250 fee); at the end of the 
  duration the interest payments stop and you can withdraw w/o fee.
*/
public class CD extends Account{
	LocalDate CDday;
	int CDmonth;
	boolean duringCD(){
		LocalDate nowDate =LocalDate.now();
		return (ChronoUnit.MONTHS.between(lastInterestDate,nowDate)>CDmonth)?true:false;
	}
	
	public CD(int balanceSet,String AccountName,int Interest,int CDMonth){
		super(balanceSet,AccountName,Interest);
		CDmonth = CDMonth;
		CDday = LocalDate.now();
		System.out.println("CD account " + name + " create");
	}
	public void withdraw(int withdrawMoney){
		if(duringCD()){
			bankBalance = bankBalance - (int)(bankBalance*0.05);
			System.out.println("Extra fee during CD duration" + bankBalance*0.05);
		}
		super.withdraw(withdrawMoney);
	}
	public void deposit(int depositMoney){
		if(duringCD()){
			System.out.println("ERROR");
		}
		else{
			super.deposit(depositMoney);
		}
	}
	public void computeInterest(){
		LocalDate nowDate =LocalDate.now();
		long months =(duringCD())?CDmonth:ChronoUnit.MONTHS.between(lastInterestDate,nowDate);
		
		lastInterestDate=nowDate;
		System.out.println("The months after last month compute interest: " + months);
		System.out.println("The interest rate is: " + interest + "% and interest is " + (bankBalance*interest/12/100*months));
		bankBalance += (bankBalance*interest/12/100*months);
		printBalance();
	};
}