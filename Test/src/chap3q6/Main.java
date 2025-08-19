package chap3q6;

// static global and local variable

class Emp{
	//static
	static String companyname = "RISHIraj pvt.ltd";
	//global
	int id;
	double bonus;
	String name;
	
	public Emp(int id, double bonus, String name) {
		super();
		this.id = id;
		this.bonus = bonus;
		this.name = name;
	}
	
	 void displayInfo() {
		 //local variable
		 double bonus = 50000;
		 System.out.println(companyname);
		 System.out.println(id);
		 System.out.println(bonus);
		 System.out.println(name);
		 
	}
	 
	 
	
	
	
}

public class Main {

	public static void main(String[] args) {
		Emp emp = new Emp(1, 4000, "rishi");
		emp.displayInfo();
		

	}

}
