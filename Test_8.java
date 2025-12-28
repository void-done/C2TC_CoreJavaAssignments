package activity_one;

class C2 {
    void show(int a) {
        System.out.println("Value from C2: " + a);
    }
}

class D2 extends C2 {
    @Override
    void show(int a) {
        System.out.println("Value from D2: " + a);
    }
}

public class Test_8 {
    public static void main(String[] args) {
        C2 obj = new D2();   // Upcasting
        obj.show(10);       // Correct method call
    }
}
