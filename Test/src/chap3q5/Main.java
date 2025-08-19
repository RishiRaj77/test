package chap3q5;
// pojo 
class Emp{
	private int id ;
	private String name;
	private String addres;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAddres() {
		return addres;
	}
	public void setAddres(String addres) {
		this.addres = addres;
	}

}

public class Main {

	public static void main(String[] args) {
		Emp emp = new Emp();
		emp.setId(1);
		emp.setName("harshu");
		emp.setAddres("vrindavan");
		System.out.println(emp.getId());
		System.out.println(emp.getName());
		System.out.println(emp.getAddres());
		

	}

}
