package chap12;

public class main {

	public static void main(String[] args) {
		
		Pojo_Data obj1 = new Pojo_Data(1,"radhe",10);
		Pojo_Data obj2 = new Pojo_Data(2,"rishi",20);
		Pojo_Data obj3 = new Pojo_Data(3,"raj",30);
		Pojo_Data obj4 = new Pojo_Data(4,"sahil",40);
		Pojo_Data obj5 = new Pojo_Data(5,"aman",50);
		
		list<Pojo_data>objlist =new Arraylist<Pojo_data>();
		objlist.add(obj1);
		objlist.add(obj2);
		objlist.add(obj3);
		objlist.add(obj4);
		objlist.add(obj5);
		
		operation op =new operation();
		
		op.insertData(objlist);
		op.showAll();
		System.out.println("------------------------------");
		
		op.updateData(id,name);
		op.showAll();
		System.out.println("-----------------------------");
		
		op.deleteData(id);
		op.showAll();
		System.out.println("-----------------------------");
		
		op.searchData(id,name);
		op.showAll();
		System.out.println("-----------------------------");
		
		
		
		
		
		

	}

}
