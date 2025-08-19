package chap5q4;

class Emp{
	int id;
	String name;
	double salary;
	
	public Emp(int id, String name, double salary) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
	}

	@Override
	public String toString() {
		return "Emp [id=" + id + ", name=" + name + ", salary=" + salary + "]";
	}
	
	 void updateSal(double salary) {
		System.out.println(salary);

	}
	 void updateSal(double salary,double bonus) {
			System.out.println(salary+bonus);

		}
	 void getPosition() {
		System.out.println("this is emp RISHI ");

	}
	 
}

class Manager extends Emp{

	int id;
	String name;
	double salary;
	
	public Manager(int id, String name, double salary, int id2, String name2, double salary2) {
		super(id, name, salary);
		id = id2;
		name = name2;
		salary = salary2;
	}
	
	@Override
	public String toString() {
		return "Manager [id=" + id + ", name=" + name + ", salary=" + salary + "]";
	}
	
	@Override
	void getPosition() {
		// TODO Auto-generated method stub
		System.out.println("this manager krishna ");
	}
		
}


public class Main {

	public static void main(String[] args) {
		Emp emp = new Emp(1, "rishi", 500000);
		emp.updateSal(10000);
		System.out.println(emp);
		emp.updateSal(1000000, 10000);
		System.out.println(emp);
		
		Manager manager = new Manager(1, "krshna ", 100000, 2, "madanmohan", 400000);
		System.out.println(manager);
		
		emp.getPosition();
		manager.getPosition();
		

	}

}
