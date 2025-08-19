package chap5q5;
final class Emp{
	final int id;
	final String companyname;
	
	//constructer 
	public Emp(int id, String companyname) {
		super();
		this.id = id;
		this.companyname = companyname;
	}
	
		final void diplayInfo() {
		System.out.println(id);
		System.out.println(companyname);

	}
}
public class Main {

	public static void main(String[] args) {
		Emp emp = new Emp(101, "paradox");
		emp.diplayInfo();

	}

}
