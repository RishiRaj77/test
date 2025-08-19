package chp5q1;


class Emp {
	
	String name = " emp";
	double salary ;
	//constructer 
	public Emp(double salary) {
		
		this.salary = salary;
		System.out.println(" emp constr");
	}
	// method 
	 void displayinfo() {
		 System.out.println("name " + name  );
		 System.out.println("salary " + salary );

	}
	
 class Emp1 extends Emp{

	 Emp1(double salary) {
		super(salary); // call superclass constr
		System.out.println(" manager constr");
		// TODO Auto-generated constructor stub
	}
	 
	 @Override
	void displayinfo() {
		// TODO Auto-generated method stub
		super.displayinfo();
		System.out.println("parent " + super.name);
		System.out.println("child name " + name);
	}
	
	
	
}

public class Main {

	public static void main(String[] args) {
	Emp1 emp1 = new Emp1(50000);
	emp1.displayinfo();

	}

}
