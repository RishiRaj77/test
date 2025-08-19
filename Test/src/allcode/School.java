package allcode;

public class School {
    
    // static variable (common for all students)
    static String schoolName = "Bal Vikas Vidyalay";
    
    // non-static variables
    int id;
    String name;
    
    // Constructor
    public School(int id, String name) {
        this.id = id;
        this.name = name;
    }
    
    // Non-static method
    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("School: " + schoolName); // accessing static var
    }

    // toString method
    @Override
    public String toString() {
        return "School [id=" + id + ", name=" + name + ", school=" + schoolName + "]";
    }
    
    // main method
    public static void main(String[] args) {
        School s1 = new School(1, "Rishi");
        School s2 = new School(2, "Raj");
        
        // Method calls
        s1.display();
        s2.display();
        
        // Constructor + toString()
        System.out.println(s1);
        System.out.println(s2);
        
        // Access static variable
        System.out.println("Static variable (school name): " + School.schoolName);
    }
}
