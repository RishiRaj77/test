package chap4q1;

class Address{
	String ad ;

	@Override
	public String toString() {
		return "Address [ad=" + ad + "]";
	}

	public Address(String ad) {
		super();
		this.ad = ad;
	}
	
}

class Hobby{


	@Override
	public String toString() {
		return "hobby [hob=" + hob + "]";
	}

	String hob;

	public Hobby(String hob) {
		super();
		this.hob = hob;
	}
	
	
}

class Emp{
	public Emp(int id, String name, Address ad, Hobby hob) {
		super();
		this.id = id;
		this.name = name;
		this.ad = ad;
		this.hob = hob;
	}
	
	int id;
	@Override
	public String toString() {
		return "Emp [id=" + id + ", name=" + name + "]";
	}

	String name ;
	Address ad;
	Hobby hob;
	
	
	
	
}

public class Main {

	public static void main(String[] args) {
		Emp ob1 = new Emp(1, "Harsh", new Address("Palghar"), new Hobby("Cycling"));
		
			System.out.println(ob1);
	}

}
