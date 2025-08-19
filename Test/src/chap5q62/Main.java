package chap5q62;

class Animal {
    void eat() {
        System.out.println("Animal eats.");
    }
}

class Dog extends Animal {
    void bark() {
        System.out.println("Dog barks.");
    }
}

class Cat extends Animal {
    void meow() {
        System.out.println("Cat meows.");
    }
}



public class Main {

	public static void main(String[] args) {
		Cat cat = new Cat();
		cat.meow();
		cat.eat();
		
		Dog dog = new  Dog();
		dog.bark();
		dog.eat();
		

	}

}
