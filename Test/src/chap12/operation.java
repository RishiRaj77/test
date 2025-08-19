package chap12;

import java.util.Iterator;
import java.util.List;

public class operation implements implement{
	
	List<Pojo_Data> db = new Arraylist<Pojo_Data>();
	@Override
	public void insertData(list<Pojo_Data>list) {
		db.addAll(list);
		System.out.println("insterted");
		
		
	}
	@Override
	public void updateData(int id ,String name) {
		iterator<Pojo_data> it = db.iterator();
		
		while (it.hasNext()) {
			Pojo_Data d = (type) it.next();
			if (d.getId()==id) {
				d.setName(name);
				
			}
			
		}
		
		
		
		
	}
	@Override
	public void deleteData() {
		Iterator<Pojo_Data> it = db.iterator();
		
		while (it.hasNext()) {
			Pojo_Data d =  it.next();
			if (d.getId() == id) {
				it.remove();
				
			}
			
		}
		
		
	}
	@Override
	public void searchData() {
		Iterator<Pojo_Data> it = db.iterator();
		
		while (it.hasNext()) {
			Pojo_Data d =  it.next();
			if (d.getId() == id) {
				System.out.println("id found");
				System.err.println(d);
			}
				
			}
			
			
	
	
	}	
	@Override
	public void showData() {
	Iterator<Pojo_Data> it = db.iterator();
		
		while (it.hasNext()) {
			Pojo_Data d =  it.next();
			System.err.println(d);
		
	
	
	}

	

	

}
