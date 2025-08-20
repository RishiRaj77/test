package allcode;

public class q3 {
    // 🔹 private → only inside this class
    private int privateId = 101;

    // 🔹 default → accessible only within same package
    String defaultName = "Default Student";

    // 🔹 protected → accessible in same package & subclasses in other packages
    protected String protectedName = "Protected Student";

    // 🔹 public → accessible everywhere
    public String publicName = "Public Student";

    // Public method to access private member
    public void showPrivate() {
        System.out.println("Private ID: " + privateId);
    }
}
