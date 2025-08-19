package chap3q2;

// parametrised constructor

class Act{
	 void calSal(double salary) {
		 System.out.println(salary);
		// TODO Auto-generated method stub

	}
	 void calSal(double salary,double bonus) {
		 System.out.println(salary+bonus);
			// TODO Auto-generated method stub

		}
	 void calSal(double salary,double bonus,double tax) {
		 System.out.println(salary+bonus-tax);
			// TODO Auto-generated method stub

		}
	
}

public class Main {

	public static void main(String[] args) {
		Act act = new Act();
		act.calSal(10000);
		act.calSal(10000, 5);
		act.calSal(10000, 5, 3);
		

	}

}
