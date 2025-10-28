package fundamentals;

public class BankTransactions {
	
	static int mainBalance= 100000;
	
//int depositeAmount;
	
	public void deposit(int depositAmount) {
		mainBalance = mainBalance + depositAmount;
	}
    public void withdrawl(int withdrawl) {
    	if (mainBalance >= withdrawl) {
    	mainBalance = mainBalance - withdrawl;
    } else {
    	System.out.println("Insufficient fund");
    }
    }
	
    public void displayBalance() {
      	System.out.println("Balanace Amount:" +mainBalance);
    }
  
    public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		BankTransactions iciciBank = new BankTransactions();
		iciciBank.displayBalance();
		System.out.println(".................Deposite 5000.............. ");
		iciciBank.deposit(5000);
		iciciBank.displayBalance();
		
        System.out.println(".................Withdrawal 3000............");
		BankTransactions hdfcBank = new BankTransactions();
		hdfcBank.withdrawl(3000);
		hdfcBank.displayBalance(); 
		
        System.out.println(".................Withdrawal 110000............");
		BankTransactions sbiBank = new BankTransactions();
		hdfcBank.withdrawl(110000);

	}

}
