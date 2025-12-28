package activity_one;

class A3 {
    void display() {
        System.out.println("A display");
    }
}

class B3 extends A3 {
    @Override
    void display() {
        System.out.println("B display");
    }
}

public class Test_5 {
    public static void main(String[] args) {
        A3 obj1 = new A3();
        obj1.display();   // A display

        A3 obj2 = new B3();
        obj2.display();   // B display (runtime polymorphism)
    }
}
