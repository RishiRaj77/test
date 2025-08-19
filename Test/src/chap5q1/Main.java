package chap5q1;
// super key word
class A{
	int a = 10;
	 void show() {
		 System.out.println("good game");

	}
}

class B extends A {
	int a= 20;
	
	void meth() {
		super.show();
		System.out.println("abb bol na bhai "+ super.a);
	}
}

public class Main {
	public static void main(String[] args) {
		B b = new B();
		b.meth();
		
	}

}
