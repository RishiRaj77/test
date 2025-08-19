package chap3q3;

// overloading

class Cal{
	
	 void addNum(double n1,double n2) {
		 System.out.println(n1+n2);
		
	}
	 void addNum(double n1,double n2,double n3) {
		System.out.println(n1+n2+n3);

	}
}



public class Main {

	public static void main(String[] args) {
		Cal cal = new Cal();
		cal.addNum(1, 2);
		cal.addNum(1, 2, 3);
		

	}

}
