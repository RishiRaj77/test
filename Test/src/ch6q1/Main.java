package ch6q1;

interface SecurePay{
	String SECURITY_LVL =" high";
	
	 void authenticate(); // operation
	 void encryption(); 
}

abstract class PaymentMethod{
	
	public PaymentMethod(String transactionID) {
		
		this.transactionID = transactionID;
	}

	String transactionID; // concrete operation
	
	 void initiateTransaction() {
		System.out.println(" transaction started :" + transactionID);
	}
	 
	abstract void pay(double amount ); // abstract operation 	
}

class Creditcardpayment extends PaymentMethod implements SecurePay{
	String cardNumber;

	public Creditcardpayment(String transactionID, String cardNumber) {
		super(transactionID);
		this.cardNumber = cardNumber;
	}
	
	
	@Override
	void pay(double amount) {
		System.out.println(" paying " + amount + "  using credit card " + cardNumber);
		
	}
	@Override
	public void authenticate() {
		  System.out.println(" Authenticating Credit Card Payment...");
		// TODO Auto-generated method stub
		
	}
	@Override
	public void encryption() {
		System.out.println("Encrypting Credit Card data...");
		// TODO Auto-generated method stub
		
	}
	
}

public class Main {
	public static void main(String[] args) {
		Creditcardpayment creditcardpayment = new Creditcardpayment("xnxxx", "122-22-2--2222");
		creditcardpayment.initiateTransaction();
		creditcardpayment.authenticate();
		creditcardpayment.encryption();
		creditcardpayment.pay(3500.0 );
		
		System.out.println("security level:" + SecurePay.SECURITY_LVL);
	}

}
