1. Instance Variables and Method
public class Instance  {
    int x = 10;
    void display() {
        System.out.println("Value of x: " + x);
    }
    public static void main(String[] args) {
        Instance obj = new Instance();
        obj.display();
    }
}

2. Local Variables and Method
public class Local {
    void sum() {
        int a = 5, b = 7;
        System.out.println("Sum: " + (a+b));
    }
    public static void main(String[] args) {
        Local obj = new Local();
        obj.sum();
    }
}

3. Static Variable and Method
public class Variable {
    static int count = 0;
    static void increment() {
        count++;
        System.out.println("Count: " + count);
    }
    public static void main(String[] args) {
        increment();
        increment();
    }
}

4. Parameterized Method with Variables
public class Parameterized {
    void multiply(int a, int b) {
        int result = a * b;
        System.out.println("Result: " + result);
    }
    public static void main(String[] args) {
        Parameterized obj = new Parameterized();
        obj.multiply(4, 5);
    }
}