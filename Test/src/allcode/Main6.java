package allcode;



class Emp {
	
	int id;
	String name;
	Adresss adresss;
	Hobby hobby;
	
	public Emp(int id, String name, String adresss, String hobby) {
		super();
		this.id = id;
		this.name = name;
		this.adresss = adresss;
		this.hobby = hobby;
	}
	@Override
	public String toString() {
		return "Emp [id=" + id + ", name=" + name + ", adresss=" + adresss + ", hobby=" + hobby + "]";
	}
	
	class Hobby{
		
		String h1;
		String h2;
		public Hobby(String h1,String h2) {
			super();
			this.h1 = h1;
			this.h2 = h2;
			
		
		}
		@Override
		public String toString() {
			return "Hobby [h1=" + h1 + ", h2=" + h2 + "]";
		}
	}
	
	class Adresss{
		String a1;
		String a2;
		public Adresss (String a1,String a2) {
			super();
			this.a1 = a1;
			this.a2 = a2;
			
		
		}
		@Override
		public String toString() {
			return "Adresss"
					+ " [a1=" + a1 + ", a2=" + a2 + "]";
		}
		
	}
		
}

public class Main6 {
	public static void main(String[] args) { 
		Adresss adresss = new Adresss("nyc", "mum");
		Hobby hobby = new Hobby("football","football");
		Emp emp = new Emp(1, "rishi", adresss, hobby);
		System.out.println(emp);
		
		
		
	}


}
