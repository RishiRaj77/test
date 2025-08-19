package chap5q2;

class C {
	C meth() {
		System.out.println("Methood of C");
		return this;
	}
}

class D extends C{
	@Override
	D meth() {
		System.out.println("Method of D");
		return this;
	}
}

public class Main {

	public static void main(String[] args) {
		D d = new D();
		d.meth();
		

	}

}
