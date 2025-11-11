import account.*;
 
public class Application{
	public void main(String[] args){
		Checking CheckingAccount = new Checking(10000,"CHTEST",12);
		CheckingAccount.printBalance();
		CheckingAccount.withdraw(2000);
		CheckingAccount.withdraw(200);
		CheckingAccount.deposit(2000);
		CheckingAccount.dayChange(10);//假設過了十天
		CheckingAccount.computeInterest();
		
		CD CDAccount = new CD(10000,"CDTEST",12,12);
		CDAccount.printBalance();
		CDAccount.withdraw(2000);
		CDAccount.deposit(2000);
		CDAccount.dayChange(10);//假設過了十天
		//CDAccount.computeInterest();
	}
}