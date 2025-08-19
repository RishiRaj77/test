package chap3q32;

//overriding

class Animal{
	 void sound() {
		 System.out.println("animal make sound");
		// TODO Auto-generated method stub

	} 
}

class Cat extends Animal{
	@Override
	void sound() {
		System.out.println(" meow meoww ");
		
	}
	
}



public class Main {

	public static void main(String[] args) {
		Cat cat =new Cat();
		cat.sound();
		

	}

}
