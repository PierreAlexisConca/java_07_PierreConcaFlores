package ClaseConRetorno;

public class ClaseConRetorno {
    public int multiplicar(int a, int b) {
        return a * b;
    }

    public int dividir(int a, int b) {
        if (b == 0) return 0;
        return a / b;
    }

    public static void main(String[] args) {
        ClaseConRetorno op = new ClaseConRetorno();
        System.out.println("Multiplicación: " + op.multiplicar(4, 5));
        System.out.println("División: " + op.dividir(20, 4));
    }
}
