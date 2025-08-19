package allcode;

class Account {
	 void calSal(double salary) {
		 System.out.println(salary);
	
	}
	  void calSal(double salary,double bonus) {
		  System.out.println(salary+bonus);
	

	}
	  void calSal(double salary,double bonus,double tax) {
		  System.out.println(salary+bonus-bonus);

	}
}

public class Main1 {

	public static void main(String[] args) {
		Account account = new Account();
		account.calSal(1000);
		account.calSal(1000, 500);
		account.calSal(1000, 500, 250);
		
		

	}

}
