package allcode;

public class ch1q1 {
	class Emp{
		
		int id ;
		String name;
		String address;
		double salary;
		
		void dispalyInfo() {
			System.out.println(name);
			System.out.println(id);
			System.out.println(salary);
			System.out.println(address);

		}
		public Emp(int id, String name, String address, double salary) {
			super();
			this.id = id;
			this.name = name;
			this.address = address;
			this.salary = salary;
		}

		@Override
		public String toString() {
			return "Emp [id=" + id + ", name=" + name + ", address=" + address + ", salary=" + salary + "]";
		}
		
	}

	public static void main(String[] args) {
		  Emp emp1 = new Emp(101, "John Doe", "123 Main St", 50000);
	        System.out.println(emp1);
	        emp1.dispalyInfo();
	
		// TODO Auto-generated method stub

	}

}
