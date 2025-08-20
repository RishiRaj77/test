package ch5q6;

import allcode.q3;

public class New {
    public static void main(String[] args) {
        q3 obj = new q3();

        // ❌ private → NOT accessible
        // System.out.println(obj.privateId);

        // ❌ default → NOT accessible (outside package)
        // System.out.println(obj.defaultName);

        // ❌ protected → NOT accessible (outside package without subclass)
        // System.out.println(obj.protectedName);

        // ✅ public → accessible everywhere
        System.out.println("Public: " + obj.publicName);

        // ✅ access private via public method
        obj.showPrivate();
    }
}
