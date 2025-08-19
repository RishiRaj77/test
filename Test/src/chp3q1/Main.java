package chp3q1;

 // static method and variable

class Emp {
	int id = 1;
	String name = "rishi";
	static String comany = "tesla";
	static String depart = " devloper";
	
	 void displayInfo() {
		 System.out.println(id);
		 System.out.println(name);
		

	}
	 
	 void impInfo() {
		 System.out.println(comany);
		 System.out.println(depart);
		

	}
	
}

public class Main {

	public static void main(String[] args) {
		Emp emp = new Emp();
		emp.displayInfo();
		emp.impInfo();
		

	}

}
