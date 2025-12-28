package activity_one;

import java.util.Scanner;

class C1 {}
class D1 extends C1 {}

public class Test_7 {
    public static void main(String[] args) {

        C1 obj = new D1();   // Upcasting
        C1 b = obj;         // No cast needed

        System.out.println("Casting successful");

        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println("Number: " + n);
    }
}
