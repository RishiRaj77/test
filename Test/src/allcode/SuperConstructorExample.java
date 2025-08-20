package allcode;

class MyAnimal {
    MyAnimal() {
        System.out.println("MyAnimal constructor called");
    }
}

class Cat extends MyAnimal {
    Cat() {
        super(); // Calls MyAnimal class constructor
        System.out.println("Cat constructor called");
    }
}

public class SuperConstructorExample {
    public static void main(String[] args) {
        Cat c = new Cat();
    }
}
