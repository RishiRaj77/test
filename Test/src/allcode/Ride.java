package allcode;

class Animal {
    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

public class Ride {
    public static void main(String[] args) {
        Animal a = new Animal();
        a.sound();   // Parent class method

        Dog d = new Dog();
        d.sound();   // Child class method (Overridden)

        Animal obj = new Dog(); // Runtime Polymorphism
        obj.sound(); // Child ka method chalega
    }
}
