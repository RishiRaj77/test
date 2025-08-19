package chap5q3;

class Bank {
    double getRateOfInterest() {
        return 0.0;
    }
}

class SBI extends Bank {
    @Override
    double getRateOfInterest() {
        return 5.5;
    }
}

class ICICI extends Bank {
    @Override
    double getRateOfInterest() {
        return 6.0;
    }
}

public class Main {
	public static void main(String[] args) {
		
		  Bank bank;

	        bank = new SBI();
	        System.out.println("SBI Interest Rate: " + bank.getRateOfInterest() + "%");

	        bank = new ICICI();
	        System.out.println("ICICI Interest Rate: " + bank.getRateOfInterest() + "%");	
		
	}

}
