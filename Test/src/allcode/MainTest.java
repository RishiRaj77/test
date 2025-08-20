package allcode;

public class MainTest {
    public static void main(String[] args) {
        q3 obj = new q3();

        // ❌ private → NOT accessible directly
        // System.out.println(obj.privateId);

        // ✅ access private via public method
        obj.showPrivate();

        // ✅ default (same package) → accessible
        System.out.println("Default: " + obj.defaultName);

        // ✅ protected (same package) → accessible
        System.out.println("Protected: " + obj.protectedName);

        // ✅ public → always accessible
        System.out.println("Public: " + obj.publicName);
    }
}
