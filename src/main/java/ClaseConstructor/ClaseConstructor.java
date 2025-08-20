package ClaseConstructor;

public class ClaseConstructor {
    int a, b;

    public ClaseConstructor(int a, int b) {
        this.a = a;
        this.b = b;
    }

    public int sumar() {
        return a + b;
    }

    public static void main(String[] args) {
        ClaseConstructor op = new ClaseConstructor(8, 12);
        System.out.println("Suma con constructor: " + op.sumar());
    }
}
