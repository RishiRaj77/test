package allcode;

public class q1 {
	
	int id;
	String name;
	String address;
	double salary;   // Changed from int → double

	// Constructor
	public q1(int id, String name, String address, double salary) {
		this.id = id;
		this.name = name;
		this.address = address;
		this.salary = salary;
	}
	
    // Method to display info
    public void displayInfo() {
        System.out.println("Employee Details:");
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println("Address: " + address);
    }

	// toString() method
	@Override
	public String toString() {
		return "q1 [id=" + id + ", name=" + name + ", address=" + address + ", salary=" + salary + "]";
	}

	// Main method
	public static void main(String[] args) {
		q1 e1 = new q1(101, "Rohan Sharma", "Delhi, India", 55000.75);
	    q1 e2 = new q1(102, "Priya Verma", "Mumbai, India", 65000.00);

	    // Using displayInfo()
	    e1.displayInfo();
	    System.out.println("-----------------");
	    e2.displayInfo();

	    // Using toString()
	    System.out.println("-----------------");
	    System.out.println(e1);
	    System.out.println(e2);
	}
}
