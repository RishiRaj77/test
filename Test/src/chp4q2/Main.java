package chp4q2;

class Emp{
	public Emp(int id, String name) {
		super();
		this.id = id;
		this.name = name;
	}
	int id;
	String name;
	
	@Override
	protected void finalize() throws Throwable {
		System.out.println(" finilize called for emp " + id + "--" +name);
		super.finalize();
	}
}

public class Main {

	public static void main(String[] args) {
	Emp emp = new Emp(1, "rishi");
	Emp emp2 = new Emp(2, "krshna");
	
	emp = null;
	emp2 = null;
	
	// request garbage collector
	System.gc();
	
    try {
        Thread.sleep(2000); // give time for GC (just for demo)
    } catch (InterruptedException e) {
        e.printStackTrace();
    }
	
	System.out.println(" end of main method");
	
	

	}

}
