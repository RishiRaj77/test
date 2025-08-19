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

class Emp extends Account{
	
	@Override
	void calSal(double salary) {
		System.out.println("child " + salary);
	}
}

public class Main5 {

	public static void main(String[] args) { 
		Emp emp = new Emp();
		emp.calSal(129000);
		

	}

}
